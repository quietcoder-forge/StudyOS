> **Repository setup note:** The initial documentation and release metadata have been published. The runnable source archive is not yet committed to this repository. The ZIP package is available separately from this ChatGPT conversation; upload it to the repository or attach it to a GitHub Release before sharing the repository as a runnable download.

# StudyOS 0.2.0

**A local-first, bilingual study workspace by SmirForge.**

StudyOS keeps study time, tests, planning, books, and reviews on your computer in SQLite. Normal use does not require an account, paid API, cloud service, or internet connection.

## Run on Windows

1. Install Python 3.9 or newer.
2. Extract the StudyOS 0.2.0 ZIP package into a normal folder.
3. Open the extracted StudyOS directory.
4. Double-click run_studyos.bat.
5. Keep the console window open while using StudyOS; closing it stops the local server.

The application listens only on 127.0.0.1 and is not exposed to your local network.

## Run on Linux / macOS

```bash
python3 server.py
```

StudyOS starts at port 8765 and tries the next local ports if the default is occupied. To request a specific port:

```bash
STUDYOS_PORT=9000 python3 server.py
```

## Data location

The database is created automatically on first launch:

- Windows: %APPDATA%/StudyOS/studyos.db
- Linux/macOS: ~/.local/StudyOS/studyos.db

Data is stored outside the extracted application folder, so replacing the application files normally does not remove your records. Create a backup before a major update.

## Features in 0.2.0

- English and Persian UI, RTL support, light/dark themes, and responsive layouts.
- Dashboard with study time, questions, accuracy, active days, streaks, and activity charts.
- Stopwatch and Pomodoro timer with persisted state.
- Study-session and test-session logging, including time, question counts, results, and error notes.
- Subject-specific books with configurable initial chapter creation.
- Arbitrarily nested sections and subsections, per-section target/completed question counts, and aggregated progress.
- Link test sessions to a section; logged test totals contribute to that branch's progress.
- Per-section review intervals, due/upcoming review queues, and review history.
- Optional browser review notifications. Browser permission and an open StudyOS tab are required; this release does not provide background push notifications.
- Time-drain tracking (for example, YouTube) with duration, target limit, a 14-day chart, and activity history.
- Downloadable monthly or yearly standalone HTML reports with charts and tables. Open the report in a browser and use Print / Save as PDF for a PDF copy.
- Tasks, exams, notes, calendar, analytics, CSV export, and SQLite backup/validated restore.
- About page with creator GitHub and Telegram links.
- Additive database migration from 0.1.0 to schema version 2; existing study records are retained.

## Run checks

```bash
python -m unittest discover -s tests -v
node --check assets/app.js
python -m py_compile server.py
```

See TEST_REPORT.md and FEATURE_STATUS.md for verification details and the exact scope of this release.

## Known limitations

- No standalone Windows .exe or installer is included. The .bat launcher requires Python 3.9+.
- Review notifications are checked while the app is open; there are no background or push notifications.
- Reports are exported as HTML, not native XLSX/PDF. Use the browser's print dialog to save the report as PDF.
- The calendar provides a month view; the annual contribution heatmap uses the Gregorian calendar.
- Each linked test session adds its total question count to the linked section's progress. Manual completed counts remain separately editable. Question-by-question records and a dedicated question analysis notebook are not included.
- Recurring task generation, note attachments, achievements, and full accessibility / multi-version Windows QA remain future work.

## Privacy

- No analytics or tracking code is included.
- Study records are not sent to an external service.
- The local server binds to loopback only.
- Backup files contain your StudyOS database and should be kept private.

## License

No open-source license has been selected for this project yet. Do not assume unrestricted reuse, redistribution, or modification rights.

Made with care by SmirForge · [GitHub](https://github.com/quietcoder-forge) · [Telegram](https://t.me/smirforge)
