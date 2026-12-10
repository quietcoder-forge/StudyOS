# StudyOS 0.2.3 — verification scope

This report documents the automated checks configured for the 0.2.3 release. The corresponding GitHub Actions run status is authoritative for whether each job passed on the release commit.

## Backend regression coverage

The Python unittest suite runs against a temporary SQLite database and includes:
- Subject creation with omitted fields.
- Subject creation with `archived: null` and `position: null`, reproducing the reported failure.
- Verification that those values normalize to zero and explicit archive state/position values are preserved.
- Existing CRUD, statistics, timer, CSV, backup/restore, migration, date validation, book hierarchy, linked test, and review scheduling tests.

## Windows workflow checks

The Windows workflow:
- Validates and extracts the canonical `StudyOS-v0.2.3.zip` source archive.
- Runs the backend test suite, JavaScript syntax check, and Python compilation.
- Builds the actual one-file `StudyOS.exe` on a Windows runner.
- Launches the executable and validates the root HTML, JavaScript/CSS/SVG assets, health/data/statistics APIs.
- Sends a subject-create request with null hidden fields and verifies the returned defaults.
- Publishes the Windows executable only after the required tests and smoke test complete successfully.

## Android workflow checks

The Android workflow:
- Runs the same canonical source archive backend tests.
- Synchronizes the Android client from the canonical source.
- Validates JavaScript syntax and embedded Python modules.
- Runs Android embedded-server HTTP and SQLite round-trip tests, including the null subject-field regression.
- Builds the release APK and checks package ID, version code/name, minimum SDK, supported native ABIs, ZIP integrity, and APK signature.

## Scope and limitations

- CI checks execute on GitHub-hosted runners; they do not prove compatibility with every physical Windows PC or Android device.
- The Android release must still be opened and exercised on a real device.
- A successful APK build/signature check does not guarantee Play Protect will treat every sideload installation identically.
- The Windows executable smoke test verifies the actual EXE process and the local HTTP endpoints; it does not exercise every UI workflow.
