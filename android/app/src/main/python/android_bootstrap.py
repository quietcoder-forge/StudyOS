"""Android entry point for the existing StudyOS local Python backend."""
from __future__ import annotations

import os
import threading
from pathlib import Path
from http.server import ThreadingHTTPServer

_httpd = None
_server_lock = threading.Lock()


def start(data_dir: str, web_root: str, port: int = 8765) -> int:
    """Start the StudyOS HTTP server once and return its listening port."""
    global _httpd
    with _server_lock:
        if _httpd is not None:
            return int(_httpd.server_address[1])

        os.environ["STUDYOS_DATA_DIR"] = str(data_dir)
        os.environ["STUDYOS_PORT"] = str(int(port))

        import server

        server.ROOT = Path(web_root).resolve()
        server.DATA_DIR = Path(data_dir).resolve()
        server.DB_PATH = server.DATA_DIR / "studyos.db"
        server.HOST = "127.0.0.1"
        server.PORT = int(port)
        server.init_db()

        httpd = ThreadingHTTPServer((server.HOST, server.PORT), server.Handler)
        _httpd = httpd
        worker = threading.Thread(target=httpd.serve_forever, name="StudyOS-HTTP", daemon=True)
        worker.start()
        return int(httpd.server_address[1])


def stop() -> None:
    """Stop the embedded server (used by host-side integration tests)."""
    global _httpd
    with _server_lock:
        httpd = _httpd
        _httpd = None
    if httpd is not None:
        httpd.shutdown()
        httpd.server_close()
