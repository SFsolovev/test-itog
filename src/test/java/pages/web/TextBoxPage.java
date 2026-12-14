package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** Страница формы https://demoqa.com/text-box */
public class TextBoxPage extends BasePage {

    // поля формы
    private static final By FULL_NAME = By.id("userName");
    private static final By EMAIL = By.id("userEmail");
    private static final By CURRENT_ADDRESS = By.id("currentAddress");
    private static final By PERMANENT_ADDRESS = By.id("permanentAddress");
    private static final By SUBMIT = By.id("submit");

    // блок с результатом. id внутри него повторяют id полей формы,
    // поэтому ищем строго внутри #output
    private static final By OUT_NAME = By.cssSelector("#output #name");
    private static final By OUT_EMAIL = By.cssSelector("#output #email");
    private static final By OUT_CURRENT = By.cssSelector("#output #currentAddress");
    private static final By OUT_PERMANENT = By.cssSelector("#output #permanentAddress");

    public TextBoxPage(WebDriver driver) {
        super(driver);
    }

    public TextBoxPage open() {
        openPath("/text-box");
        return this;
    }

    public TextBoxPage fillForm(String name, String email, String currentAddress, String permanentAddress) {
        type(FULL_NAME, name);
        type(EMAIL, email);
        type(CURRENT_ADDRESS, currentAddress);
        type(PERMANENT_ADDRESS, permanentAddress);
        return this;
    }

    public TextBoxPage submit() {
        click(SUBMIT);
        return this;
    }

    public String getOutputName() {
        return visible(OUT_NAME).getText();
    }

    public String getOutputEmail() {
        return visible(OUT_EMAIL).getText();
    }

    public String getOutputCurrentAddress() {
        return visible(OUT_CURRENT).getText();
    }

    public String getOutputPermanentAddress() {
        return visible(OUT_PERMANENT).getText();
    }

    /** Блок результата появился? (проверка без ожидания — для негативного сценария) */
    public boolean isOutputShown() {
        return !driver.findElements(OUT_NAME).isEmpty();
    }

    /** Поле email подсвечено как ошибочное (класс field-error). */
    public boolean isEmailMarkedAsError() {
        try {
            return wait.until(ExpectedConditions.attributeContains(EMAIL, "class", "field-error"));
        } catch (TimeoutException e) {
            return false;
        }
    }
}