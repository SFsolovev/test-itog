package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

/** Экран статьи: содержимое во встроенном браузере (WebView). */
public class ArticleScreen extends BaseScreen {

    private static final By GOT_IT = By.xpath("//*[@text='Got it']");
    private static final By TITLE = By.xpath("(//*[@resource-id='pcs']//android.widget.TextView)[1]");
    private static final By DESCRIPTION = By.xpath("//*[@resource-id='pcs-edit-section-title-description']");

    public ArticleScreen(AndroidDriver driver) {
        super(driver);
        visible(TITLE);                // ждём загрузку статьи
        tapIfPresent(GOT_IT, 3);       // подсказка «Customize your toolbar»
    }

    public String getTitle() {
        return visible(TITLE).getText();
    }

    public String getDescription() {
        return visible(DESCRIPTION).getText();
    }

    /** Прокручивает статью до текста (например, заголовка раздела). */
    public boolean scrollTo(String text) {
        return swipeUntilVisible(By.xpath("//android.webkit.WebView//*[@text='" + text + "']"), 20);
    }
}