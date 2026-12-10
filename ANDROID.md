# StudyOS Android build

The Android project is stored under `android/`. The `Build signed Android APK` GitHub Actions workflow synchronizes the original StudyOS 0.2.0 Python/HTML/CSS/JavaScript source from `StudyOS-v0.2.0-1.zip`, runs the backend and Android-bridge smoke tests, builds the APK, verifies its signature, and publishes it to GitHub Releases.

The Android client embeds the existing Python HTTP server and SQLite database. It is not a remote website wrapper. See `android/README.md` for architecture, build instructions, data location, and the signing-key update limitation.