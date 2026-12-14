package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.Config;

import java.time.Duration;
import java.util.List;

/** Общие действия для экранов Wikipedia: ожидания, клики, всплывающие окна, свайпы. */
public abstract class BaseScreen {

    protected static final String ID = "org.wikipedia:id/";

    protected final AndroidDriver driver;
    protected final WebDriverWait wait;

    protected BaseScreen(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(Integer.parseInt(Config.get("mobileTimeout"))));
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        visible(locator).click();
    }

    /** Есть ли элемент на экране — ждём не дольше seconds секунд. */
    protected boolean isPresent(By locator, int seconds) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(seconds))
                    .until(ExpectedConditions.presenceOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /** Нажимает элемент, только если он появился (для необязательных всплывающих окон). */
    protected void tapIfPresent(By locator, int seconds) {
        if (isPresent(locator, seconds)) {
            driver.findElement(locator).click();
        }
    }

    protected static By accessibilityId(String value) {
        return AppiumBy.accessibilityId(value);
    }

    /** Свайп снизу вверх — прокрутка содержимого вниз. */
    protected void swipeUp() {
        Dimension size = driver.manage().window().getSize();
        int x = size.width / 2;
        int startY = (int) (size.height * 0.75);
        int endY = (int) (size.height * 0.30);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, startY))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), x, endY))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(List.of(swipe));
    }

    /** Прокручивает, пока элемент не появится на экране. */
    protected boolean swipeUntilVisible(By locator, int maxSwipes) {
        for (int i = 0; i <= maxSwipes; i++) {
            List<WebElement> found = driver.findElements(locator);
            if (!found.isEmpty() && found.get(0).isDisplayed()) {
                return true;
            }
            swipeUp();
        }
        return false;
    }
}