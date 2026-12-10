#!/usr/bin/env python3
"""Copy the canonical StudyOS ZIP sources into the Android app bundle."""
from __future__ import annotations

import pathlib
import zipfile

ROOT = pathlib.Path(__file__).resolve().parents[1]
ZIP_PATH = ROOT / "StudyOS-v0.2.3.zip"
ANDROID = ROOT / "android"


def main() -> None:
    if not ZIP_PATH.is_file():
        raise SystemExit(f"Canonical source package not found: {ZIP_PATH}")
    python_dir = ANDROID / "app" / "src" / "main" / "python"
    web_dir = ANDROID / "app" / "src" / "main" / "assets" / "studyos"
    (web_dir / "assets").mkdir(parents=True, exist_ok=True)
    python_dir.mkdir(parents=True, exist_ok=True)
    with zipfile.ZipFile(ZIP_PATH) as archive:
        names = set(archive.namelist())
        required = {
            "StudyOS/server.py", "StudyOS/index.html", "StudyOS/VERSION",
            "StudyOS/assets/app.js", "StudyOS/assets/styles.css",
            "StudyOS/assets/github-mark.svg", "StudyOS/tests/test_backend.py",
        }
        missing = required - names
        if missing:
            raise SystemExit("Source package is incomplete: " + ", ".join(sorted(missing)))
        version = archive.read("StudyOS/VERSION").decode("utf-8").strip()
        if version != "0.2.3":
            raise SystemExit(f"Expected canonical source version 0.2.3, found {version!r}")
        for source, target in (
            ("StudyOS/server.py", python_dir / "server.py"),
            ("StudyOS/index.html", web_dir / "index.html"),
            ("StudyOS/assets/app.js", web_dir / "assets" / "app.js"),
            ("StudyOS/assets/styles.css", web_dir / "assets" / "styles.css"),
            ("StudyOS/assets/github-mark.svg", web_dir / "assets" / "github-mark.svg"),
        ):
            target.write_bytes(archive.read(source))

    js_path = web_dir / "assets" / "app.js"
    js = js_path.read_text(encoding="utf-8")
    old = "function downloadBlob(blob,name){const a=document.createElement('a');const url=URL.createObjectURL(blob);a.href=url;a.download=name;document.body.append(a);a.click();a.remove();setTimeout(()=>URL.revokeObjectURL(url),1000)}"
    new = """function downloadBlob(blob,name){if(window.StudyOSBridge&&typeof window.StudyOSBridge.saveBase64==='function'){const reader=new FileReader();reader.onloadend=()=>{const value=String(reader.result||'');const base64=value.includes(',')?value.slice(value.indexOf(',')+1):'';window.StudyOSBridge.saveBase64(base64,name,blob.type||'application/octet-stream')};reader.readAsDataURL(blob);return}const a=document.createElement('a');const url=URL.createObjectURL(blob);a.href=url;a.download=name;document.body.append(a);a.click();a.remove();setTimeout(()=>URL.revokeObjectURL(url),1000)}"""
    if old not in js:
        raise SystemExit("Could not locate expected downloadBlob function; refusing to patch the wrong source.")
    js_path.write_text(js.replace(old, new, 1), encoding="utf-8")
    print(f"Android bundle synchronized from StudyOS {version}")


if __name__ == "__main__":
    main()
