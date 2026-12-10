# Changelog

## 0.2.0 — Books, reviews, habit analytics, and reports

- Added subject-specific books with configurable chapter creation and recursively nested sections.
- Added per-section question targets, manual completed counts, and linked test-session progress.
- Added configurable section review intervals, review history, due/upcoming queues, and optional in-app browser notifications.
- Added time-drain logging and a 14-day activity chart.
- Added downloadable monthly/yearly standalone HTML reports with print-to-PDF support.
- Added About page with GitHub and Telegram links and a local GitHub mark asset.
- Added responsive layouts for new modules and expanded Persian/English localization.
- Added schema version 2 migration while preserving version 1 study records.
- Strengthened section hierarchy, test/subject consistency, input validation, backup restore, and regression coverage.
- Added GitHub Actions CI for backend tests and syntax checks.

## 0.1.0 — Initial functional build

- Created an offline, local-first bilingual study workspace.
- Added local SQLite storage and a loopback-only Python HTTP server.
- Added dashboard, subjects/topics, timer, study logs, tests, tasks, exams, notes, calendar, analytics, reports, and settings pages.
- Added English default and Persian RTL switching.
- Added SQLite backup/restore and CSV export.
- Added backend integration tests and an initial browser UI smoke test.
