# Source package publication status — StudyOS 0.2.3

The canonical runnable StudyOS source package is published in the repository as `StudyOS-v0.2.3.zip`.

- Canonical source archive: [StudyOS-v0.2.3.zip](https://github.com/quietcoder-forge/StudyOS/raw/refs/heads/main/StudyOS-v0.2.3.zip)
- Current application version: `0.2.3` (root `VERSION`, packaged `StudyOS/VERSION`, and desktop server version are aligned).
- Windows build: [StudyOS v0.2.3 — Windows](https://github.com/quietcoder-forge/StudyOS/releases/tag/v0.2.3-windows)
- Android build: [StudyOS v0.2.3 — Android](https://github.com/quietcoder-forge/StudyOS/releases/tag/v0.2.3-android)

The historical `StudyOS-v0.2.0-1.zip` file may remain in the repository for traceability, but it is obsolete and is not used by the current Windows or Android workflows. Both platform workflows build from `StudyOS-v0.2.3.zip`.

## Automated validation

The 0.2.3 Windows workflow validates the source ZIP, runs the backend suite, checks JavaScript/Python syntax, builds and launches the actual EXE on a Windows runner, tests local endpoints, and verifies subject creation when hidden `archived` and `position` values are null.

The 0.2.3 Android workflow validates and extracts the same source ZIP, runs the backend suite, synchronizes the Android app, runs the embedded-server/SQLite regression tests, builds the APK, and verifies package metadata, ABIs, and signature.

See [TEST_REPORT.md](TEST_REPORT.md) for the automated coverage and platform-testing limitations.
