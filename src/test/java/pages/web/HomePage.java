package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

/** Главная страница demoqa с карточками разделов. */
public class HomePage extends BasePage {

    private static final By CARDS = By.cssSelector(".card");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        openPath("/");
        return this;
    }

    public int getCardsCount() {
        return allVisible(CARDS).size();
    }

    public List<String> getCardNames() {
        return allVisible(CARDS).stream()
                .map(WebElement::getText)
                .map(String::trim)
                .collect(Collectors.toList());
    }

    /** Кликает по карточке раздела с указанным названием и ждёт перехода. */
    public void openSection(String sectionName) {
        By card = By.xpath("//div[contains(concat(' ', normalize-space(@class), ' '), ' card ')]"
                + "[.//h5[normalize-space()='" + sectionName + "']]");

        String oldUrl = driver.getCurrentUrl();
        click(card);
        wait.until(d -> !d.getCurrentUrl().equals(oldUrl));
    }
}