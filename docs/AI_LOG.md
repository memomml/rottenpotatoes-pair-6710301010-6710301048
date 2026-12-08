# AI_LOG

| Date | Who | Tool | What it produced | How it was verified | Kept or rejected |
|---|---|---|---|---|---|
| 2026-12-08 | memomml and Fujimoto301 | none (instructor sample draft) | findByRating draft and 2 tests | 4 tests from the Javadoc, 3 red on the draft; mutant caught; ./mvnw -B verify green | rejected mutable ArrayList, sorting, null-returns-all, unsafe label().equals(), and bad null test; kept findByRatingReturnsMoviesWithThatRating and @see cross-references |
