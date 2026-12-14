package tests.web;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.web.WebTablesPage;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class WebTablesTest extends BaseTest {

    @DataProvider(name = "queries")
    public Object[][] queries() {
        // запрос, сколько строк должно остаться
        return new Object[][]{
                {"Cierra", 1},      // по имени
                {"Cantrell", 1},    // по фамилии
                {"Legal", 1},       // по отделу
        };
    }

    @Test(dataProvider = "queries", description = "Поиск в таблице оставляет только подходящие строки")
    public void searchFiltersRows(String query, int expectedCount) {
        WebTablesPage page = new WebTablesPage(driver).open();
        System.out.println("До поиска: " + page.getRows());

        List<String> rows = page.search(query).getRows();
        System.out.println("Поиск '" + query + "': " + rows);

        assertEquals(rows.size(), expectedCount, "Неверное число строк: " + rows);
        assertTrue(rows.stream().allMatch(r -> r.contains(query)), "Есть строка без '" + query + "': " + rows);
    }

    @Test(description = "Поиск по несуществующему значению очищает таблицу")
    public void searchWithoutMatchesShowsNoRows() {
        List<String> rows = new WebTablesPage(driver).open()
                .search("qwerty12345")
                .getRows();

        assertTrue(rows.isEmpty() || rows.get(0).contains("No rows found"),
                "Таблица должна быть пустой, а в ней: " + rows);
    }
}