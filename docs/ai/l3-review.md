# Review of docs/ai/l3-draft.md

Reviewed by: Student A and Student B (line by line, against docs/intent/movie-filter.md
and the customer proxy's answers).

Decision: แก้ (fix) / ตัด (cut) / เก็บ (keep). Problem types: customer did not ask /
answers for the customer / not testable / correct.

| Line | Text in draft | Problem | Decision |
|---|---|---|---|
| 14 | REQ-1: recognise exactly five ratings: G, PG, PG-13, R, NC-17 |  |  |
| 15 | REQ-2: a movie with any other rating value shall be rejected when added |  |  |
| 16 | REQ-3: filter returns every catalog movie whose rating equals that rating |  |  |
| 17 | REQ-4: result contains no movie whose rating differs from the selected one |  |  |
| 18 | REQ-5: the filter operation shall accept exactly one rating per call |  |  |
| 19 | REQ-6: unfiltered list ordered by release date, newest first |  |  |
| 20 | REQ-7: filtered list ordered newest first, same rule as REQ-6 |  |  |
| 21 | REQ-8: equal release dates have a deterministic order |  |  |
| 22 | REQ-9: no match returns an empty list and shall not throw an exception |  |  |
| 23 | REQ-10: invalid rating rejected with an error naming the five ratings |  |  |
| 24 | REQ-11: filter shall not modify the catalog; same rating gives equal results |  |  |
| 25 | REQ-12: no login, no personal data |  |  |
| 26 | REQ-13: in memory, plain Java, no database |  |  |
| 27 | REQ-14: result includes each movie's title, rating and release date |  |  |
| 37 | AC-1.1: selecting a rating returns only movies with that rating |  |  |
| 38 | AC-1.2: every movie with the selected rating appears |  |  |
| 39 | AC-1.3: value outside the five ratings rejected with an error |  |  |
| 40 | AC-1.4: no matching movie returns an empty result without an exception |  |  |
| 41 | AC-1.5: the selection takes one call and needs no login |  |  |
|  | Story 3: Clear empty result |  |  |
|  | Section 4, assumptions 1 to 10 |  |  |
|  | Section 5: "Suitability is not the same as rating." |  |  |
