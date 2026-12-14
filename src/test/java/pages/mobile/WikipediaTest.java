package tests.mobile;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.mobile.ArticleScreen;
import pages.mobile.SearchScreen;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class WikipediaTest extends BaseMobileTest {

    @Test(description = "Сценарий 1: результаты поиска содержат ключевое слово")
    public void searchResultsContainKeyword() {
        List<String> titles = home.openSearch().search("Appium").getResultTitles();
        System.out.println("Результаты: " + titles);

        assertFalse(titles.isEmpty(), "Нет результатов поиска");
        assertTrue(titles.get(0).contains("Appium"), "Первый результат не про Appium: " + titles);
    }

    @DataProvider(name = "articles")
    public Object[][] articles() {
        // запрос, заголовок статьи, описание
        return new Object[][]{
                {"Appium", "Appium", "Automation for Apps"},
        };
    }

    @Test(dataProvider = "articles", description = "Сценарий 2: открытие статьи и проверка заголовка")
    public void openArticleAndCheckTitle(String query, String title, String description) {
        SearchScreen search = home.openSearch().search(query);
        assertTrue(search.hasResult(title), "Нет результата '" + title + "': " + search.getResultTitles());

        ArticleScreen article = search.openResult(title);
        assertEquals(article.getTitle(), title, "Неверный заголовок статьи");
        assertEquals(article.getDescription(), description, "Неверное описание статьи");
    }

    @Test(description = "Сценарий 3: прокрутка статьи до раздела References")
    public void scrollArticleToSection() {
        ArticleScreen article = home.openSearch().search("Appium").openResult("Appium");
        assertTrue(article.scrollTo("References"), "Раздел 'References' не найден после прокрутки");
    }
}