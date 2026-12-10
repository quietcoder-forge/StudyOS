# Release scope — 0.2.0

| Module | Status | Notes |
|---|---|---|
| English/Persian localization | Implemented | English default; Persian RTL supported |
| SQLite persistence | Implemented | Local database, foreign keys, indexes, WAL, additive schema v2 migration |
| Dashboard | Implemented | Actual records, KPIs, activity chart, goals and summaries |
| Study timer | Partial | Stopwatch and Pomodoro countdown; no background timer worker |
| Study log | Implemented | Session CRUD, date, duration, type, questions and notes |
| Subjects and topics | Partial | Subject CRUD/archive and topic checklist; no advanced curriculum analytics |
| Books and nested sections | Implemented | Books per subject; arbitrary nested section tree; question target and progress |
| Linked test progress | Implemented | Test sessions can be linked to a section; session total contributes to section progress |
| Review scheduling | Partial | Per-section intervals, history and due/upcoming queue; browser notifications require open app |
| Time drains / habits | Implemented | Activity duration/target, 14-day chart and records |
| Test tracker | Partial | Aggregated sessions and error notes; not question-by-question |
| Planner | Partial | Tasks, due dates, priorities, completion; recurrence field stored only |
| Exams | Partial | Exam records and preparation status |
| Notes | Partial | Plain text, tags, favorite, pin; no attachments/rich text |
| Calendar | Partial | Month view and annual Gregorian heatmap |
| Analytics | Partial | Study/test/habit summaries and charts |
| Reports | Implemented | Monthly/yearly standalone HTML report; browser print can save PDF |
| Backup/restore | Implemented | SQLite snapshot, integrity/FK validation, supported legacy migration |
| CSV export | Implemented | Supported database resources |
| Native Windows executable | Not built | .bat launcher requires Python 3.9+ |
| Background push notifications | Not implemented | Review notification check runs only while app is open |
| XLSX export | Not implemented | Monthly/yearly report is HTML |
| Full accessibility and cross-version Windows QA | Not verified | Requires broader platform testing |

“Implemented” means the listed workflow is connected to local data. “Partial” describes the explicit subset, not the full possible feature set.
