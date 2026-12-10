from __future__ import annotations
import json
import pathlib
import sys
import tempfile
import unittest
import urllib.error
import urllib.request

PROJECT = pathlib.Path(__file__).resolve().parents[1]
PYTHON_DIR = PROJECT / "app" / "src" / "main" / "python"
WEB_DIR = PROJECT / "app" / "src" / "main" / "assets" / "studyos"
sys.path.insert(0, str(PYTHON_DIR))
import android_bootstrap


class AndroidBackendSmokeTest(unittest.TestCase):
    def setUp(self):
        self.temp = tempfile.TemporaryDirectory(prefix="studyos-android-test-")
        self.port = android_bootstrap.start(self.temp.name, str(WEB_DIR), 0)
        self.base = f"http://127.0.0.1:{self.port}"

    def tearDown(self):
        android_bootstrap.stop()
        self.temp.cleanup()

    def request(self, path, method="GET", payload=None):
        data = None if payload is None else json.dumps(payload).encode("utf-8")
        request = urllib.request.Request(
            self.base + path, data=data, method=method,
            headers={"Content-Type": "application/json"} if data is not None else {},
        )
        try:
            with urllib.request.urlopen(request, timeout=4) as response:
                return response.status, response.read()
        except urllib.error.HTTPError as error:
            return error.code, error.read()

    def test_health_and_web_assets(self):
        status, body = self.request("/api/health")
        self.assertEqual(status, 200)
        self.assertTrue(json.loads(body)["ok"])
        status, html = self.request("/")
        self.assertEqual(status, 200)
        self.assertIn(b"StudyOS", html)
        status, js = self.request("/assets/app.js")
        self.assertEqual(status, 200)
        self.assertIn(b"downloadBlob", js)

    def test_sqlite_data_round_trip(self):
        status, body = self.request(
            "/api/subjects", "POST",
            {"name": "Android smoke test", "archived": None, "position": None},
        )
        self.assertEqual(status, 201)
        created = json.loads(body)["item"]
        self.assertEqual(created["archived"], 0)
        self.assertEqual(created["position"], 0)
        status, body = self.request("/api/data")
        self.assertEqual(status, 200)
        data = json.loads(body)
        self.assertEqual(data["subjects"][0]["id"], created["id"])
        self.assertEqual(data["subjects"][0]["name"], "Android smoke test")

    def test_subject_create_defaults_hidden_fields_when_omitted(self):
        status, body = self.request("/api/subjects", "POST", {"name": "No hidden fields"})
        self.assertEqual(status, 201)
        created = json.loads(body)["item"]
        self.assertEqual(created["archived"], 0)
        self.assertEqual(created["position"], 0)


if __name__ == "__main__":
    unittest.main(verbosity=2)
