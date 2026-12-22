# AI_LOG

| Date | Who | Tool | What it produced | How it was verified | Kept or rejected |
|---|---|---|---|---|---|
| 2026-12-08 | memomml and Fujimoto301 | none (instructor sample draft) | findByRating draft and 2 tests | 4 tests from the Javadoc, 3 red on the draft; mutant caught; ./mvnw -B verify green | rejected mutable ArrayList, sorting, null-returns-all, unsafe label().equals(), and bad null test; kept findByRatingReturnsMoviesWithThatRating and @see cross-references |
| 2026-12-22 | memomml and Fujimoto301 | Claude Code (Claude Sonnet 5.5) | MoviesController handlers index, newForm and create | 3 slice tests green on the draft; running app: GET /movies/1 was 404 and the rating list showed only -- choose --; our 2 tests for these were red on the draft and green after our fix | kept index, newForm and create; added show and ratings |
| 2026-12-22 | Fujimoto301 | AI assistant | จัดลำดับขั้นตอนการทำงานให้ (Lab L5) | ตรวจลำดับขั้นเทียบกับใบงาน L5_worksheet.md และผลรัน ./mvnw -B verify | kept |
| 2026-12-22 | memomml and Fujimoto301 | Claude Code (Claude Sonnet 5.5) | V2__add_reviews.sql, the reviews table, from the committed ReviewEntity and V1 | read line by line; ./mvnw -B test finds the table, movieSavedWithTwoReviewsReadsBackTwo stays red until the cascade | kept table, columns, check constraint and index; added ON DELETE CASCADE to fk_reviews_movie |
| 2026-12-22 | Fujimoto301 | AI assistant | จัดลำดับขั้นตอนการทำงานให้ (Lab L6) | ตรวจลำดับขั้นเทียบกับใบงาน L6_worksheet.md และผลรัน ./mvnw -B test | kept |
