# AI_LOG

| Date | Who | Tool | What it produced | How it was verified | Kept or rejected |
|---|---|---|---|---|---|
| 2026-12-17 | 6810301005-creator and backdawnx | none (instructor sample draft) | findByRating draft and 2 tests | 4 tests from the instructor's solution slides, 3 red on the draft; mutant caught; ./mvnw -B verify green | rejected the body and the null test; kept 1 test and the @see idea |
| 2026-12-17 | 6810301005-creator and backdawnx | Claude Opus 5.5 | step-by-step guidance, pasting kit files, formatting, test and mutant runs, facts in docs/A1.md | ./mvnw -B verify green: 44 tests, 0 Checkstyle violations | kept; no test or method body drafted by Claude |
| 2026-12-17 | 6810301005-creator and backdawnx | Gemini | wording of the defect explanations, the @see reason and the reflection in docs/A1.md | checked against the contract and the 3 red tests | kept after editing |
| 2026-12-24 | 6810301005-creator and backdawnx | Claude Code (Claude Sonnet 5.5) | MoviesController handlers index, newForm and create | 3 slice tests green on the draft; running app: GET /movies/1 was 404 and the rating list showed only -- choose --; our 2 tests for these were red on the draft and green after our fix | kept index, newForm and create; added show and ratings |
| 2026-12-24 | backdawnx | Claude | worksheet blanks 7.2, 7.3, 7.6, 8.2, 8.3 and 8.5 | 55 tests green and the running app checked in the browser | kept |