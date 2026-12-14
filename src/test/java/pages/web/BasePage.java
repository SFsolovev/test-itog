package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.ElementClickInterceptedException;
import utils.Config;

import java.time.Duration;
import java.util.List;

/** Общие действия для всех страниц: открыть, найти, кликнуть, ввести текст. */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(Config.timeout()));
    }

    /** Открывает страницу по пути относительно baseUrl, например "/text-box". */
    protected void openPath(String path) {
        driver.get(Config.baseUrl() + path);
        removeAds();
    }

    /** Убирает рекламный баннер и футер, которые перекрывают элементы на demoqa. */
    protected void removeAds() {
        ((JavascriptExecutor) driver).executeScript(
                "document.querySelectorAll('#fixedban, footer, #adplus-anchor, iframe[id^=google_ads]')"
                        + ".forEach(e => e.remove());");
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected List<WebElement> allVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    protected void click(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        // behavior: 'instant' — прокрутка мгновенная, без анимации,
        // иначе клик может произойти, пока страница ещё едет
        js.executeScript("arguments[0].scrollIntoView({block: 'center', behavior: 'instant'});", element);
        try {
            element.click();
        } catch (ElementClickInterceptedException e) {
            // элемент перекрыт (баннер demoqa, липкий футер) — кликаем через JavaScript
            js.executeScript("arguments[0].click();", element);
        }
    }

    protected void type(By locator, String text) {
        WebElement field = visible(locator);
        field.clear();
        field.sendKeys(text);
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}