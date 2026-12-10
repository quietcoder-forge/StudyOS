# StudyOS 0.2.3

<p align="center">
  <strong>A local-first, bilingual study workspace by SmirForge.</strong><br>
  <sub>Plan study sessions, track tests, organize subjects, and review progress — with your data stored locally.</sub>
</p>

<p align="center">
  <a href="README_FA.md">فارسی</a> · <a href="README_EN.md">English</a> · <a href="https://github.com/quietcoder-forge">Creator</a> · <a href="https://t.me/smirforge">Telegram</a>
</p>

<p align="center">
  <a href="https://github.com/quietcoder-forge/StudyOS/releases/tag/v0.2.3-windows"><img alt="Windows download" src="https://img.shields.io/badge/Windows-v0.2.3-blue?style=for-the-badge"></a>
  <a href="https://github.com/quietcoder-forge/StudyOS/releases/tag/v0.2.3-android"><img alt="Android download" src="https://img.shields.io/badge/Android-v0.2.3-3DDC84?style=for-the-badge"></a>
  <a href="https://github.com/quietcoder-forge/StudyOS/actions"><img alt="GitHub Actions" src="https://img.shields.io/github/actions/workflow/status/quietcoder-forge/StudyOS/build-windows-exe.yml?branch=main&label=Windows%20CI"></a>
</p>

## Downloads

| Platform | Version | Download |
|---|---:|---|
| Windows | 0.2.3 | [StudyOS.exe](https://github.com/quietcoder-forge/StudyOS/releases/tag/v0.2.3-windows) |
| Android | 0.2.3 | [StudyOS-Android.apk](https://github.com/quietcoder-forge/StudyOS/releases/tag/v0.2.3-android) |
| Source | 0.2.3 | [StudyOS-v0.2.3.zip](https://github.com/quietcoder-forge/StudyOS/raw/refs/heads/main/StudyOS-v0.2.3.zip) |

**Release 0.2.3 fixes subject creation:** the form no longer submits hidden `archived` and `position` fields as null, and the backend normalizes null values to safe defaults. A regression test covers the exact failing request.

## What StudyOS includes

- Study dashboard with study time, question totals, accuracy, activity, goals, and streaks.
- Stopwatch and Pomodoro timer with saved state.
- Study-session and test-session logs, including duration, results, and error notes.
- Subjects and topics, including archive/restore.
- Subject-specific books, chapters, and arbitrarily nested sections.
- Question targets and linked test-session progress.
- Per-section review intervals, review history, and due/upcoming queues.
- Time-drain tracking with a 14-day chart.
- Tasks, exams, notes, calendar, analytics, and CSV export.
- Monthly and yearly standalone HTML reports.
- SQLite backup and restore, including validation of restored databases.
- English and Persian UI, RTL layout, light/dark themes, and responsive screens.

## Windows

**Standalone EXE (recommended):** Download [StudyOS.exe v0.2.3](https://github.com/quietcoder-forge/StudyOS/releases/tag/v0.2.3-windows). Python is not required.

**Run from source:** Download and extract [StudyOS-v0.2.3.zip](https://github.com/quietcoder-forge/StudyOS/raw/refs/heads/main/StudyOS-v0.2.3.zip), install Python 3.9+, and run `run_studyos.bat`. Keep the console window open while using the app.

The local server listens on 127.0.0.1. It is not exposed to the local network.

### Windows troubleshooting

If Chrome opens but shows a blank page or `ERR_EMPTY_RESPONSE`, fully exit all running `StudyOS.exe` processes before launching the new copy. An older process can keep port 8765 occupied, so the browser may connect to the wrong instance.

## Android

Download [StudyOS-Android.apk v0.2.3](https://github.com/quietcoder-forge/StudyOS/releases/tag/v0.2.3-android).

- Minimum Android version: Android 7.0 (API 24).
- Supported ABIs: arm64-v8a and x86_64.
- The app embeds the Python server and SQLite database; it is not just a remote website wrapper.
- Study data lives in the app's private storage.

**Important update note:** the earlier v0.2.1 sideload build was signed with a temporary CI key that is not retained. The v0.2.3 APK may therefore not install over that older build. Export a database backup from StudyOS first, uninstall the older app, install v0.2.3, then restore the backup. Uninstalling Android apps removes their private app data.

For future update-compatible Android releases, configure the persistent signing secrets described in [android/README.md](android/README.md). The workflow uses those secrets when present; otherwise it creates a temporary signing key.

## Data and backups

The database is created automatically:

| Platform | Database path |
|---|---|
| Windows | `%APPDATA%/StudyOS/studyos.db` |
| Linux / macOS | `~/.local/StudyOS/studyos.db` |
| Android | App-private `files/studyos-data/studyos.db` |

Desktop updates normally leave the database in place because it is outside the application folder. On Android, export a backup before uninstalling or clearing app data. Store backups privately because they contain study records.

## Run from source

Requirements: Python 3.9 or newer.

```bash
python3 server.py
```

The server uses port 8765 by default and checks subsequent local ports if that port is already in use. Set `STUDYOS_PORT=9000` to request another port.

## Development and verification

From the extracted `StudyOS` directory:

```bash
python -m unittest discover -s tests -v
node --check assets/app.js
python -m py_compile server.py
```

GitHub Actions additionally builds and smoke-tests the Windows EXE, runs Android embedded-server tests, builds the APK, checks package metadata and supported ABIs, and verifies the APK signature. CI does not replace testing on a physical Android device.

## Known limitations

- Review reminders are evaluated while the app is open; background push delivery is not included.
- Reports are HTML. Use the browser print dialog to save them as PDF; native XLSX export is not included.
- Some planner, notes, calendar, and analytics features remain partial; see [FEATURE_STATUS.md](FEATURE_STATUS.md).
- Full accessibility and broad real-device/browser compatibility testing remain ongoing.

## Privacy

- Normal use does not require an account, paid API, cloud service, or internet connection.
- Study records stay in the local SQLite database.
- The desktop server binds to loopback only.
- No analytics or tracking code is included.

## License

No open-source license has been selected. Do not assume unrestricted reuse, redistribution, or modification rights.

Made with care by **SmirForge** · [GitHub](https://github.com/quietcoder-forge) · [Telegram](https://t.me/smirforge)
