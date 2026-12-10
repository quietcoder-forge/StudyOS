# StudyOS 0.2.3

**A local-first, bilingual study workspace by SmirForge.**

StudyOS helps organize study sessions, subjects, test logs, books, nested topics, reviews, tasks, exams, notes, analytics, and backups. Data is stored locally in SQLite.

## Get StudyOS

- **Windows:** [Download StudyOS.exe v0.2.3](https://github.com/quietcoder-forge/StudyOS/releases/tag/v0.2.3-windows)
- **Android:** [Download StudyOS-Android.apk v0.2.3](https://github.com/quietcoder-forge/StudyOS/releases/tag/v0.2.3-android)
- **Source:** [Download StudyOS-v0.2.3.zip](https://github.com/quietcoder-forge/StudyOS/raw/refs/heads/main/StudyOS-v0.2.3.zip)

**0.2.3 fixes subject creation** by preventing hidden `archived` and `position` fields from being serialized as null and by normalizing null values safely in the backend.

## Documentation

- [فارسی — راهنمای کامل](README_FA.md)
- [English — Full guide](README_EN.md)
- [Android architecture and signing](android/README.md)
- [Changelog](CHANGELOG.md)
- [Feature status](FEATURE_STATUS.md)
- [Test report and CI coverage](TEST_REPORT.md)

## Highlights

- Dashboard, study timer, Pomodoro, study/test logs, statistics, and reports.
- Subjects, topics, books, nested sections, test targets, and review scheduling.
- Tasks, exams, notes, calendar, time-drain logging, CSV export, and SQLite backup/restore.
- English/Persian UI, RTL layout, light/dark themes, and responsive interface.
- Desktop and Android clients embed a local Python + SQLite backend.

## Privacy and data

Normal use does not need an account, paid API, cloud backend, or internet connection. Desktop data is stored under `%APPDATA%/StudyOS` on Windows and `~/.local/StudyOS` on Linux/macOS. Android data is stored in app-private storage. Export a backup before uninstalling Android or clearing app data.

## License

No open-source license has been selected. Do not assume unrestricted reuse or redistribution.

Made with care by [SmirForge](https://github.com/quietcoder-forge) · [Telegram](https://t.me/smirforge)
