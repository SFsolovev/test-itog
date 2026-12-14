package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

/** Главный экран с нижним меню. */
public class HomeScreen extends BaseScreen {

    private static final By SEARCH_TAB = By.xpath(
            "//*[@resource-id='" + ID + "main_nav_bar']//*[@text='Search' or @content-desc='Search']");

    public HomeScreen(AndroidDriver driver) {
        super(driver);
    }

    public SearchScreen openSearch() {
        click(SEARCH_TAB);
        return new SearchScreen(driver);
    }
}