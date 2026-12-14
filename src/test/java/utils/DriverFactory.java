package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import java.net.URL;

import java.time.Duration;

/** Создаёт WebDriver для браузера из config.properties. */
public final class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver createWebDriver() {
        WebDriver driver;
        switch (Config.browser()) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;
            case "edge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions options = new ChromeOptions();
                if (Config.headless()) {
                    options.addArguments("--headless=new");
                }
                options.addArguments("--window-size=1600,1000");
                driver = new ChromeDriver(options);
        }
        // Неявные ожидания выключены: ждём только явно, через WebDriverWait.
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
        return driver;
    }

    public static AndroidDriver createAndroidDriver() {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(Config.get("deviceName"))
                .setAppPackage(Config.get("appPackage"))
                .setAppActivity(Config.get("appActivity"))
                // данные приложения очищаются перед каждой сессией:
                // каждый тест стартует с одинакового состояния
                .setNoReset(false)
                .setNewCommandTimeout(Duration.ofSeconds(120));
        try {
            AndroidDriver driver = new AndroidDriver(new URL(Config.get("appiumUrl")), options);
            driver.manage().timeouts().implicitlyWait(Duration.ZERO);
            return driver;
        } catch (Exception e) {
            throw new RuntimeException("Не удалось подключиться к Appium: " + Config.get("appiumUrl"), e);
        }
    }
}