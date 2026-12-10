# StudyOS Android — version 0.2.3

The Android client embeds the StudyOS Python backend, SQLite database, and responsive web interface. It is not a remote website wrapper.

## Runtime design

- Python 3.12 is embedded with Chaquopy.
- The backend binds to `127.0.0.1:8765`; it is not exposed to the LAN.
- HTML, CSS, JavaScript, and the backend are synchronized from the canonical `StudyOS-v0.2.3.zip` source archive during CI.
- SQLite data is stored in the app's private internal files directory: `files/studyos-data/studyos.db`.
- On Android 10 and newer, backup/CSV/HTML report exports are written to `Downloads/StudyOS`; restore uses Android's system file picker.
- Minimum Android API: 24 (Android 7.0). Supported ABIs: `arm64-v8a` and `x86_64`.
- Review reminders are evaluated while StudyOS is open; OS-level background delivery is not guaranteed.

## Build locally

From the repository root:

```bash
python android/sync_android.py
cd android
gradle --no-daemon :app:assembleDebug
```

Use Java 17, Android SDK platform 35, build-tools 35.0.0, Gradle 8.13, and Python 3.12 for the CI-equivalent environment.

## Release signing and future updates

The Android workflow supports a persistent signing key through repository Actions secrets:

- `STUDYOS_KEYSTORE_BASE64`: base64-encoded JKS file.
- `STUDYOS_KEYSTORE_PASSWORD`: keystore password.
- `STUDYOS_KEY_ALIAS`: key alias.
- `STUDYOS_KEY_PASSWORD`: private-key password.

When all four secrets exist, CI decodes and uses that keystore. When none are configured, CI creates a one-time runner key and marks the release as temporary-key signed. A temporary-key APK is suitable for a fresh installation but cannot be guaranteed to update another APK in place.

The earlier v0.2.1 Android APK was signed with a one-time key that was not retained. Therefore, installing v0.2.3 over that build may be rejected by Android. Before replacing it:
1. Export a StudyOS database backup from the old installation.
2. Uninstall the old APK.
3. Install the v0.2.3 APK.
4. Restore the backup from Downloads/StudyOS.

Uninstalling the Android app removes its private database. The exported backup is outside the app's private storage.

For persistent updates after v0.2.3, configure the four repository secrets before publishing the next APK. Protect the keystore and passwords; never commit them to the public repository.

## Validation

CI runs the canonical backend suite, JavaScript syntax validation, Python compilation, Android embedded-server/SQLite smoke tests, Gradle release build, APK package/version/ABI checks, and signature verification. CI is not a substitute for testing on a physical device.
