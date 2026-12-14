package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

/** Страница таблицы https://demoqa.com/webtables */
public class WebTablesPage extends BasePage {

    private static final By SEARCH_BOX = By.id("searchBox");
    // строки таблицы (старая и новая разметка demoqa)
    private static final By ROWS = By.cssSelector(".rt-tbody .rt-tr-group, table tbody tr");

    public WebTablesPage(WebDriver driver) {
        super(driver);
    }

    public WebTablesPage open() {
        openPath("/webtables");
        visible(SEARCH_BOX);
        return this;
    }

    /** Вводит запрос и ждёт, пока в таблице останутся только подходящие строки. */
    public WebTablesPage search(String query) {
        type(SEARCH_BOX, query);
        String q = query.toLowerCase();
        wait.until(d -> getRows().stream().allMatch(row -> row.toLowerCase().contains(q)));
        return this;
    }

    /** Текст непустых строк таблицы. */
    public List<String> getRows() {
        return driver.findElements(ROWS).stream()
                .map(WebElement::getText)
                .map(String::trim)
                .filter(text -> !text.isBlank())
                .collect(Collectors.toList());
    }
}