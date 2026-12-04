package basic_automation_framework.factory;

import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;

import java.util.Map;

public class PlaywrightFactory {
    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext browserContext;
    private static Page page;


    public static void initBrowser(){
        // Use the locally installed Edge instead of Playwright-downloaded browsers (blocked by Carbon Black)
        playwright = Playwright.create(new Playwright.CreateOptions()
                .setEnv(Map.of("PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD", "1")));
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setChannel("msedge")
                .setHeadless(false)
                .setSlowMo(500));
        browserContext = browser.newContext();
        page = browserContext.newPage();
        page.setDefaultTimeout(30000);
    }

    public static Page getPage(){
        return page;
    }

    public static void tearDown(){
        if (browserContext != null) {
            browserContext.close();
        }
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
        page = null;
        browserContext = null;
        browser = null;
        playwright = null;
    }

}
