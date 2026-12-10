# StudyOS

<p align="center">
  <strong>A local-first study workspace for planning, tracking, and reviewing your learning.</strong><br>
  <sub>یک فضای مدیریت مطالعهٔ محلی، دوزبانه و کاربردی</sub>
</p>

<p align="center">
  <a href="README_FA.md">فارسی</a> · <a href="README_EN.md">English</a> · <a href="https://github.com/quietcoder-forge">Creator</a> · <a href="https://t.me/smirforge">Telegram</a>
</p>

<p align="center">
  <a href="https://github.com/quietcoder-forge/StudyOS/stargazers"><img alt="GitHub stars" src="https://img.shields.io/github/stars/quietcoder-forge/StudyOS?style=for-the-badge"></a>
  <a href="https://github.com/quietcoder-forge/StudyOS/releases"><img alt="Latest release" src="https://img.shields.io/github/v/release/quietcoder-forge/StudyOS?style=for-the-badge"></a>
  <a href="https://github.com/quietcoder-forge/StudyOS/actions/workflows/build-windows-exe.yml"><img alt="Build status" src="https://img.shields.io/github/actions/workflow/status/quietcoder-forge/StudyOS/build-windows-exe.yml?branch=main&label=CI"></a>
  <img alt="Version" src="https://img.shields.io/badge/version-0.2.2-5865F2">
  <img alt="Python" src="https://img.shields.io/badge/Python-3.9%2B-3776AB?logo=python&logoColor=white">
  <img alt="SQLite" src="https://img.shields.io/badge/Database-SQLite-003B57?logo=sqlite&logoColor=white">
  <img alt="Languages" src="https://img.shields.io/badge/languages-English%20%7C%20Persian-0A7B83">
  <img alt="Platform" src="https://img.shields.io/badge/platform-Windows%20%7C%20Linux%20%7C%20macOS-lightgrey">
  <img alt="License" src="https://img.shields.io/badge/license-not%20specified-lightgrey">
</p>

StudyOS is a bilingual, local-first study management application by **SmirForge**. It brings study sessions, tests, books, nested chapters, review scheduling, time-drain tracking, tasks, exams, notes, analytics, and reports into one workspace.

Your records are stored locally in SQLite. Normal use does not require an account, a paid API, a cloud backend, or an internet connection.

> **Current Windows release:** 0.2.2 · **Android release:** 0.2.1  
> **Get StudyOS:** [Windows EXE](https://github.com/quietcoder-forge/StudyOS/releases/tag/v0.2.2-windows) · [Android APK](https://github.com/quietcoder-forge/StudyOS/releases/tag/v0.2.1-android) · [Source ZIP](https://github.com/quietcoder-forge/StudyOS/blob/main/StudyOS-v0.2.0-1.zip)  
> **Languages:** [فارسی](README_FA.md) · [English](README_EN.md)

## Highlights

- **Study dashboard** — study time, questions, accuracy, active days, streaks, goals, and activity charts.
- **Study timer** — stopwatch and Pomodoro countdown with persisted state.
- **Study and test logs** — record duration, question counts, results, session type, and error notes.
- **Books and curriculum structure** — organize subjects into books, chapters, sections, and arbitrarily nested subsections.
- **Question targets** — set target and completed question counts for each section and follow aggregated progress.
- **Linked test progress** — associate a test session with a section so its question total contributes to that section.
- **Review planner** — configure review intervals per section, see due and upcoming reviews, and keep a review history.
- **Time-drain tracker** — record activities such as YouTube, set a target limit, and inspect a 14-day chart.
- **Monthly and yearly reports** — export standalone HTML reports with tables and charts; use the browser print dialog to save as PDF.
- **Student workspace** — tasks, exams, notes, calendar, analytics, CSV export, and SQLite backup/restore.
- **Bilingual interface** — English and Persian, including RTL layout, plus light and dark themes.
- **Local-first privacy** — the server binds to 127.0.0.1; study records are not sent to an external service.

## Screenshots

Screenshots will be added after capturing the released application on supported devices. No mockups are presented as real product screenshots.

## Quick start

### Windows

1. Install Python 3.9 or newer.
2. Download the [StudyOS source ZIP](https://github.com/quietcoder-forge/StudyOS/blob/main/StudyOS-v0.2.0-1.zip) or use the ready-to-run [Windows EXE release](https://github.com/quietcoder-forge/StudyOS/releases/tag/v0.2.2-windows).
3. Open the extracted StudyOS folder.
4. Double-click run_studyos.bat.
5. Keep the terminal window open while using the application. Closing it stops the local server.

### Linux and macOS

From the extracted project directory:

```bash
python3 server.py
```

The server tries port 8765 first and checks subsequent local ports if it is occupied. To request a specific port:

```bash
STUDYOS_PORT=9000 python3 server.py
```

The application is intended for local use and binds to 127.0.0.1, not to your LAN interface.

## Data storage and backups

The SQLite database is created automatically on first launch:

| Operating system | Database location |
|---|---|
| Windows | %APPDATA%/StudyOS/studyos.db |
| Linux / macOS | ~/.local/StudyOS/studyos.db |

The database is stored outside the extracted application directory. Updating the application files should therefore not normally remove your records. Create a backup before a major update.

## Development and checks

The project uses a Python HTTP server, SQLite, and a browser-based frontend (HTML, CSS, and JavaScript).

Run the baseline checks from the project directory:

```bash
python -m unittest discover -s tests -v
node --check assets/app.js
python -m py_compile server.py
```

The source archive is stored in the repository. GitHub Actions runs backend tests and builds the Windows executable; the Android workflow builds and signs the Android package. See TEST_REPORT.md and the Android release notes for exact validation scope.

## Feature status and known limitations

| Area | Status in 0.2.0 |
|---|---|
| Bilingual UI, RTL, themes, responsive layouts | Implemented |
| SQLite persistence and v1 to v2 migration | Implemented |
| Dashboard, study logs, timer, Pomodoro | Implemented |
| Books, nested sections, question targets | Implemented |
| Linked test-session progress | Implemented |
| Review intervals, queue, and history | Implemented |
| Browser review reminders | Partial — requires the app tab to remain open and browser permission |
| Time-drain logging and 14-day chart | Implemented |
| Monthly/yearly HTML reports | Implemented |
| Tasks, exams, notes, calendar, analytics | Partial — see FEATURE_STATUS.md |
| CSV export and SQLite backup/restore | Implemented |
| Native Windows executable | Available |
| Background push notifications | Not implemented |
| Native XLSX/PDF export | Not implemented; HTML reports can be printed to PDF |
| Full accessibility and cross-version Windows QA | Not yet verified |

See FEATURE_STATUS.md, CHANGELOG.md, and TEST_REPORT.md for the exact release scope.

## Privacy

- No analytics or tracking code is included.
- Study records remain in the local SQLite database.
- The local server binds to loopback only.
- No cloud account or external API is required for normal operation.
- Exported backups may contain personal information; do not publish them.

## Contributing

Bug reports, reproducible issues, and focused improvements are welcome.

1. Describe the problem and expected behavior.
2. Keep existing user data and database migrations safe.
3. Add or update regression tests for behavior changes.
4. Run the checks listed above.
5. Document limitations rather than implying unsupported behavior is complete.

Do not include personal databases, backup files, API keys, or private data in issues or pull requests.

## License

No open-source license has been selected yet. Until a license is added, do not assume that the code is available for unrestricted reuse, redistribution, or modification.

## Project links

- GitHub: https://github.com/quietcoder-forge
- Telegram: https://t.me/smirforge

Made with care by **SmirForge**.
