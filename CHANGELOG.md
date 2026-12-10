# Changelog

## 0.2.3 — Subject creation fix and synchronized releases

- Fixed subject creation when the frontend submitted hidden `archived` and `position` fields as null.
- Removed hidden subject fields from frontend numeric form serialization.
- Added backend normalization and validation for nullable subject archive/position fields.
- Added a regression test that reproduces the exact SQLite NOT NULL failure and verifies archived subjects can still be created explicitly.
- Synchronized the application version across the source package, desktop server, Windows release workflow, Android Gradle metadata, Android release workflow, and documentation.
- Updated the source archive name to `StudyOS-v0.2.3.zip`.
- Updated Android release workflow to support persistent signing secrets for future update-compatible APKs.

## 0.2.2 — Windows executable packaging

- Bundled the HTML shell, VERSION metadata, and frontend assets in the standalone Windows executable.
- Added a Windows-hosted executable smoke test for the app shell, assets, and API routes.

## 0.2.1 — Android client

- Added the Android wrapper with embedded Python HTTP server and SQLite storage.
- Added source synchronization, Android embedded-server smoke tests, APK metadata checks, and signature verification.

## 0.2.0 — Books, reviews, habit analytics, and reports

- Added subject-specific books with configurable chapter creation and recursively nested sections.
- Added per-section question targets, manual completed counts, and linked test-session progress.
- Added configurable section review intervals, review history, due/upcoming queues, and optional in-app browser notifications.
- Added time-drain logging and a 14-day activity chart.
- Added downloadable monthly/yearly standalone HTML reports with print-to-PDF support.
- Added About page with GitHub and Telegram links and a local GitHub mark asset.
- Added responsive layouts for new modules and expanded Persian/English localization.
- Added schema version 2 migration while preserving version 1 study records.

## 0.1.0 — Initial functional build

- Created an offline, local-first bilingual study workspace.
- Added local SQLite storage and a loopback-only Python HTTP server.
- Added dashboard, subjects/topics, timer, study logs, tests, tasks, exams, notes, calendar, analytics, reports, and settings pages.
- Added SQLite backup/restore and CSV export.
- Added backend integration tests.
