# District movie search tests

Selenium tests, written in Java with TestNG and the Page Object Model, for the movie search on
[district.in](https://www.district.in/).

The test chooses a city, opens the search, shows only movies, searches for the first movie on the list
and checks that the same movie is found.

## Try the demo

You need **Java 17 or newer** and **Google Chrome**. Maven downloads itself on the first run.

```bash
git clone https://github.com/ParthGawli37/ITV-Maven-District.git
cd ITV-Maven-District
./mvnw test          # Windows: mvnw.cmd test
```

Chrome opens, runs the test in a few seconds and closes. Then open `reports/ExtentReport.html` to see the
result with a screenshot.

| What to run | Command |
|---|---|
| The demo | `./mvnw test` |
| Without showing the browser | `./mvnw test -Dheadless=true` |
| In another browser | `./mvnw test -Dbrowser=edge` (or `firefox`) |
| On the live District site | `./mvnw test -Dsite=live` |
| In another city | `./mvnw test -Dcity=Pune` |

Every setting in `config.properties` can be changed the same way.

## Built to keep working

- The test runs against a small practice page bundled in `src/test/resources/demo-site`, so it does not
  break when the public site changes or is down. The same page objects also run on the live site.
- It searches for whatever movie is listed first, so it does not depend on one title being in cinemas.
- The Maven version and every library version are fixed, so a later run uses the same code as today.
- Selenium finds the matching browser driver by itself. No driver path is stored in the project.
- A GitHub Actions workflow runs the demo on every change and once a month.

If a future Chrome is too new for the Selenium version used here, raise the `selenium-java` version in `pom.xml`.

## Where things are

| Path | What it holds |
|---|---|
| `src/test/java/base` | Starting and closing the browser, shared click and typing steps |
| `src/test/java/pages` | One class for each page |
| `src/test/java/tests` | The test itself |
| `src/test/java/utils` | Settings, demo page server, report, screenshots, retry |
| `config.properties` | Site, browser, city and timeout |

Author: Parth Gawli
