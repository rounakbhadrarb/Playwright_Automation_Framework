package basic_automation_framework.base;

import com.microsoft.playwright.*;
import basic_automation_framework.factory.PlaywrightFactory;
import org.testng.annotations.*;

import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Paths;

public class BaseTest {
    protected Page page;

    @BeforeMethod
    public void setUp() {
        PlaywrightFactory.initBrowser();
        page = PlaywrightFactory.getPage();

        String url = System.getProperty("baseUrl", defaultDemoPageUrl());
        page.navigate(url);
    }

    private static String defaultDemoPageUrl() {
        URL resource = BaseTest.class.getClassLoader().getResource("framework-design-demo.html");
        if (resource == null) {
            throw new IllegalStateException("framework-design-demo.html not found in src/test/resources");
        }
        try {
            return Paths.get(resource.toURI()).toUri().toString();
        } catch (URISyntaxException e) {
            throw new IllegalStateException(e);
        }
    }

    @AfterMethod (alwaysRun = true)
    public void tearDown() {
        PlaywrightFactory.tearDown();
    }

}