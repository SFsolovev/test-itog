package tests.web;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.web.HomePage;

import static org.testng.Assert.assertTrue;

public class NavigationTest extends BaseTest {

    @DataProvider(name = "sections")
    public Object[][] sections() {
        // название карточки на главной, ожидаемый адрес раздела
        return new Object[][]{
                {"Elements", "/elements"},
                {"Forms", "/forms"},
                {"Alerts, Frame & Windows", "/alertsWindows"},
                {"Widgets", "/widgets"},
                {"Interactions", "/interaction"},
                {"Book Store Application", "/books"},
        };
    }

    @Test(dataProvider = "sections", description = "Клик по карточке на главной открывает нужный раздел")
    public void cardOpensCorrectSection(String sectionName, String expectedPath) {
        HomePage home = new HomePage(driver).open();
        home.openSection(sectionName);

        String url = home.getCurrentUrl();
        System.out.println(sectionName + " -> " + url);
        assertTrue(url.endsWith(expectedPath),
                "Раздел '" + sectionName + "' открыл неверный адрес: " + url);
    }
}