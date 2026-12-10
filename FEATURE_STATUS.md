# Feature status — StudyOS 0.2.3

| Module | Status | Notes |
|---|---|---|
| English/Persian localization | Implemented | English default; Persian RTL supported |
| SQLite persistence | Implemented | Local database, foreign keys, indexes, WAL, additive schema v2 migration |
| Subject creation and archive | Implemented | Hidden fields default safely; regression coverage for null archive/position values |
| Topics | Partial | Subject-linked topic checklist and completion state |
| Dashboard | Implemented | Actual records, KPIs, activity chart, goals and summaries |
| Study timer | Partial | Stopwatch and Pomodoro countdown; no background timer worker |
| Study log | Implemented | Session CRUD, date, duration, type, questions and notes |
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
| Native Windows executable | Available | v0.2.3 release; Python is not required |
| Android application | Available | v0.2.3 APK; Android 7.0+; arm64-v8a and x86_64 |
| Background push notifications | Not implemented | Review notification check runs only while app is open |
| XLSX export | Not implemented | Monthly/yearly report is HTML |
| Full accessibility and cross-device QA | Not verified | Requires broader platform testing |

“Implemented” means the listed workflow is connected to local data. “Partial” describes the explicit subset, not the full possible feature set.
