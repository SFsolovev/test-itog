package tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.mobile.HomeScreen;
import pages.mobile.OnboardingScreen;
import utils.DriverFactory;

/** Новая сессия на каждый тест; приветствие пропускается, тест начинается с главного экрана. */
public abstract class BaseMobileTest {

    protected AndroidDriver driver;
    protected HomeScreen home;

    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.createAndroidDriver();
        home = new OnboardingScreen(driver).skip();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}