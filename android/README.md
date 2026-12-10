# StudyOS for Android

This Android client packages the existing StudyOS 0.2.0 application rather than replacing it with a static WebView page. It runs the same Python standard-library HTTP server and SQLite database inside the app process, then displays the bundled responsive UI in Android WebView.

## Runtime design

- Python 3.12 is embedded with Chaquopy.
- The backend binds to `127.0.0.1:8765`; it is not exposed to the LAN.
- Web assets are copied from the canonical `StudyOS-v0.2.0-1.zip` during CI by `sync_android.py`.
- SQLite data is stored in the app's private internal files directory (`files/studyos-data/studyos.db`). It is removed when the app is uninstalled or its data is cleared.
- On Android 10 and newer, backup/CSV/HTML report exports are written to `Downloads/StudyOS`. Restore uses Android's system file picker.
- Review reminders are only evaluated while StudyOS is open. Android WebView notification support varies by device, so OS-level reminder delivery is not guaranteed in this APK.
- The report export is HTML; open the saved report in a browser to print it or save it as PDF.
- Supported ABIs are `arm64-v8a` and `x86_64`; minimum Android API is 24.

## Build

From the repository root:

```bash
python android/sync_android.py
cd android
gradle --no-daemon :app:assembleDebug
```

A release build can be signed by supplying `STUDYOS_KEYSTORE`, `STUDYOS_KEYSTORE_PASSWORD`, `STUDYOS_KEY_ALIAS`, and `STUDYOS_KEY_PASSWORD`. If these variables are not supplied, the local Gradle build uses the standard debug signing config. The GitHub Actions release workflow creates a dedicated one-time key for the initial sideload build and verifies the APK signature before publishing it.

## Signing and future updates

The GitHub repository is public, so the private signing key is deliberately not committed to it. The initial CI workflow generates a unique key only inside the runner. Consequently, a later APK signed with a different key cannot update the first APK in place. Before replacing the app, export a StudyOS SQLite backup. A persistent signing key must be stored in a private CI secret or another secure private location before publishing subsequent update-compatible builds.

## Validation

CI runs the original StudyOS backend test suite, host-side smoke tests of the embedded server and SQLite round trip, JavaScript syntax validation, the Android release build, and APK signature verification. CI build is not a substitute for testing the APK on a physical Android device.
