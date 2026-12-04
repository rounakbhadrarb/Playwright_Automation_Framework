# Playwright Automation Framework (Java + TestNG + Gradle)

A basic UI test automation framework built with [Playwright for Java](https://playwright.dev/java/), TestNG and Gradle, using the Page Object Model.

## Tech stack

| Tool | Version |
|---|---|
| Java (Gradle toolchain) | 21 |
| Playwright | 1.56.0 |
| TestNG | 7.11.0 |
| Gradle (wrapper) | 9.x |
| Browser | Locally installed Microsoft Edge |

## Project structure

```
app/
├── build.gradle                         # Dependencies, Java toolchain, TestNG test config
└── src/
    ├── main/java/basic_automation_framework/
    │   ├── factory/PlaywrightFactory.java   # Creates / closes Playwright, Browser, Context, Page
    │   └── pages/ProductListingPage.java    # Page object: locators + actions for the product list
    └── test/
        ├── java/basic_automation_framework/
        │   ├── base/BaseTest.java           # @BeforeMethod / @AfterMethod: start browser, open page, tear down
        │   └── tests/ProductListingTest.java# Test cases
        └── resources/
            └── framework-design-demo.html   # Demo web app under test
```

## How it works

1. `BaseTest` (`@BeforeMethod`) calls `PlaywrightFactory.initBrowser()`, which launches Edge and opens a new page.
2. The page navigates to the demo app (`src/test/resources/framework-design-demo.html`) or to the URL given by the `baseUrl` system property.
3. Test classes extend `BaseTest` and use page objects (e.g. `new ProductListingPage(page)`) to interact with the app.
4. `BaseTest` (`@AfterMethod`) calls `PlaywrightFactory.tearDown()` to close the context, browser and Playwright.

## Browser setup

The framework uses the **Microsoft Edge already installed on your machine** (`setChannel("msedge")`) and sets `PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD=1`, so Playwright does not download its own browser binaries. This avoids corporate security tools (e.g. Carbon Black) blocking those downloads.

To use Google Chrome instead, change the channel in `PlaywrightFactory` to `"chrome"`.

The browser runs **headed** (`setHeadless(false)`) with `setSlowMo(500)` so you can watch the test. Set `setHeadless(true)` for faster / CI runs.

## Prerequisites

- JDK 21 (or let the Gradle toolchain provision it)
- Microsoft Edge installed

## Running tests

Run all tests:

```powershell
.\gradlew.bat test
```

Run a single test class:

```powershell
.\gradlew.bat test --tests "basic_automation_framework.tests.ProductListingTest"
```

Force a re-run when nothing has changed:

```powershell
.\gradlew.bat test --rerun-tasks
```

On macOS/Linux use `./gradlew` instead of `.\gradlew.bat`.

## Test report

After a run, open:

```
app/build/reports/tests/test/index.html
```

## Demo app notes

The demo page lists 10 products. **Laptop Stand** and **Wireless Mouse** are out of stock, so their "Add to cart" button is disabled. Use an in-stock product (e.g. *Desk Lamp*, *Wireless Headphones*) for add-to-cart tests.
