# StudyOS architecture

## Runtime model

StudyOS 0.2.0 is designed as a local-first browser UI served by a Python standard-library HTTP server. The server binds to 127.0.0.1 and exposes the static interface plus a JSON API. Normal use has no remote service dependency.

```text
Windows launcher (.bat) / shell launcher (.sh)
        |
        v
Python server.py  ---- serves ----> index.html + assets/app.js + assets/styles.css + local SVG
        |
        +---- JSON API ------------> SQLite database (schema version 2)
                                      subjects / topics
                                      sessions / test_sessions
                                      books / book_sections / section_reviews
                                      bad_habits
                                      tasks / exams / notes / goals
                                      settings / timer_state
```

## Responsibilities

- server.py: HTTP routing, local data directory, SQLite connection management, additive schema migration, validation, statistics, backup/restore, and CSV export.
- index.html: application shell, navigation, header, and modal/toast hosts.
- assets/styles.css: responsive visual system, dark/light theme styles, and RTL support.
- assets/app.js: localization dictionaries, page rendering, forms, event handling, timer state, reports, notifications, and API calls.
- assets/github-mark.svg: locally hosted GitHub brand mark used by the About page.
- tests/test_backend.py: HTTP-level tests against an isolated temporary SQLite database.

## Persistence model

The SQLite schema uses relational foreign keys and indexes for dates, books, sections, and review dates. Books belong to subjects. Book sections belong to books and can form a parent-child tree within the same book. Parent relationships are validated against cross-book links and cycles. Review completions are stored in section_reviews; the current and next review dates are also stored on each section. Test sessions can link to a section and are validated against that book's subject. Time-drain entries are stored independently in bad_habits.

The database is stored in the operating-system user-data directory, not the application folder. Schema version 2 is applied additively. Existing session and test rows from schema version 1 are retained while nullable section-link columns and new tables are added.

## API surface

| Endpoint | Behavior |
|---|---|
| GET /api/health | Health and application version |
| GET /api/data | Loads local records, section review history, settings, and timer state |
| GET /api/stats?today=YYYY-MM-DD | Aggregated study statistics |
| POST /api/{resource} | Creates an allow-listed record, including books, sections, and time-drain entries |
| PUT /api/{resource}/{id} | Updates an allow-listed record with validation |
| DELETE /api/{resource}/{id} | Deletes a record |
| POST /api/reviews/complete/{section_id} | Records a completed review and schedules the next review |
| POST /api/timer | Persists timer state |
| PUT /api/settings/{key} | Persists one preference |
| GET /api/backup | Creates a consistent SQLite snapshot |
| POST /api/restore | Validates and restores a SQLite snapshot, migrating older supported backups |
| GET /api/export.csv?table={resource} | Exports a supported table as CSV |

Only known table names and known columns are accepted for dynamic CRUD operations. Dates use ISO YYYY-MM-DD; validation, SQLite constraints, and foreign keys provide additional safeguards.

## Security boundaries

- Loopback-only binding; no LAN listener.
- No external analytics, tracking, cloud database, or API client.
- Allow-listed SQL resource/column names; values are parameterized.
- Static-file path normalization prevents escaping the project directory.
- JSON and restore-upload sizes are capped.
- Restore checks SQLite integrity and foreign-key consistency before replacement; older supported backups are migrated before success is reported.

This is a local personal application, not a hardened multi-user server. Do not expose it through a reverse proxy or public network.
