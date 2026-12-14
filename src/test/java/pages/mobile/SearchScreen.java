package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

/** Экран поиска статей. */
public class SearchScreen extends BaseScreen {

    private static final By PROMO_CLOSE = accessibilityId("Close");
    private static final By SEARCH_BAR = By.xpath("//*[@text='Search Wikipedia']");
    private static final By SEARCH_INPUT = By.id(ID + "search_src_text");
    private static final String RESULTS = "//*[@resource-id='" + ID + "fragment_search_results']";
    private static final By RESULT_TITLES = By.xpath(RESULTS + "//android.view.View/android.widget.TextView[1]");

    public SearchScreen(AndroidDriver driver) {
        super(driver);
    }

    public SearchScreen search(String query) {
        tapIfPresent(PROMO_CLOSE, 3);      // реклама виджета поиска, если появилась
        if (!isPresent(SEARCH_INPUT, 1)) {
            click(SEARCH_BAR);             // «кнопка-поле» открывает настоящее поле ввода
        }
        visible(SEARCH_INPUT).sendKeys(query);
        visible(RESULT_TITLES);            // ждём, пока появятся результаты
        return this;
    }

    public List<String> getResultTitles() {
        return driver.findElements(RESULT_TITLES).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    /** Ждёт результат с точным заголовком; true — если появился. */
    public boolean hasResult(String title) {
        return isPresent(resultWithTitle(title), 10);
    }

    public ArticleScreen openResult(String title) {
        click(resultWithTitle(title));
        return new ArticleScreen(driver);
    }

    private static By resultWithTitle(String title) {
        return By.xpath(RESULTS + "//android.widget.TextView[@text='" + title + "']");
    }
}