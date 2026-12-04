package basic_automation_framework.base;

import com.microsoft.playwright.*;
import basic_automation_framework.factory.PlaywrightFactory;
import org.testng.annotations.*;

public class BaseTest {
    protected Page page;

    @BeforeMethod
    public void setUp() {
        PlaywrightFactory.initBrowser();
        page = PlaywrightFactory.getPage();

        String url=System.getProperty("baseUrl","file:///C:/Users/bhadr/Downloads/framework-design-demo.html");
        page.navigate(url);
    }

    @AfterMethod (alwaysRun = true)
    public void tearDown() {
        PlaywrightFactory.tearDown();
    }

}