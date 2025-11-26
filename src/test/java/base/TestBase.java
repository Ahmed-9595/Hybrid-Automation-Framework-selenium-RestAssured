package base;

import com.orangehrmlive.qa.api.EmployeeAPI;
import com.orangehrmlive.qa.factoryPage.DriverFactory;
import com.orangehrmlive.qa.pages.LoginPage;
import com.orangehrmlive.qa.utils.ConfigUtils;
import com.orangehrmlive.qa.utils.TestSessionData;
import listener.TestListener;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
@Listeners(TestListener.class)
public class TestBase {

    protected static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    private static boolean isScreenshotFolderCleaned = false;

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void setDriver(WebDriver newDriver) {

        driver.set(newDriver);

    }

    @BeforeSuite
    public void screenshotCleanUp() {
        synchronized (TestBase.class) {
            if (!isScreenshotFolderCleaned) {
                System.out.println("clean screenshot folder before run");
                TestListener.cleanScreenshotFolder();
                isScreenshotFolderCleaned = true;
            }
        }
    }

    @BeforeClass
    public void setUp(){

        driver.set(new DriverFactory().initialization());
    }

    @AfterClass
    public void tearDown() {
        if (getDriver() != null) {
            System.out.println("Closing the browser" );
            getDriver().quit();
            driver.remove();  // to remove thread local
        }
    }


}
