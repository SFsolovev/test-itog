package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

/** Экраны приветствия при первом запуске. */
public class OnboardingScreen extends BaseScreen {

    private static final By MAIN_NAV = By.id(ID + "main_nav_bar");
    // кнопки, которыми можно пройти приветствие (на разных экранах разные)
    private static final By NEXT_BUTTON = By.xpath(
            "//*[@content-desc='Forward' or @text='Get started' or @text='Continue' or @text='Skip' or @text='Done']"
                    + " | (//androidx.compose.ui.platform.ComposeView//android.widget.Button)[last()]");

    public OnboardingScreen(AndroidDriver driver) {
        super(driver);
    }

    /** Жмёт «вперёд», пока не откроется главный экран. */
    public HomeScreen skip() {
        for (int i = 0; i < 8; i++) {
            if (isPresent(MAIN_NAV, 2)) {
                return new HomeScreen(driver);
            }
            if (isPresent(NEXT_BUTTON, 5)) {
                List<WebElement> buttons = driver.findElements(NEXT_BUTTON);
                buttons.get(0).click(); // ищем заново на каждом экране — без stale element
            }
        }
        if (!isPresent(MAIN_NAV, 5)) {
            System.out.println("Застряли на экране с элементами: " + describeScreen());
        }
        visible(MAIN_NAV);
        return new HomeScreen(driver);
    }

    /** Тексты и content-desc всех элементов на экране — для диагностики. */
    private String describeScreen() {
        return driver.findElements(By.xpath("//*[@text!='' or @content-desc!='']")).stream()
                .map(e -> e.getTagName() + "[text=" + e.getText() + ", desc=" + e.getAttribute("content-desc") + "]")
                .collect(Collectors.joining("\n  ", "\n  ", ""));
    }
}