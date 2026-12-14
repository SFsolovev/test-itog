package tests.web;

import org.testng.annotations.Test;
import pages.web.HomePage;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class HomePageTest extends BaseTest {

    @Test(description = "Главная страница открывается и показывает 6 разделов")
    public void homePageShowsAllSections() {
        HomePage home = new HomePage(driver).open();

        List<String> names = home.getCardNames();
        System.out.println("Title: " + home.getTitle());
        System.out.println("Разделы: " + names);

        assertEquals(home.getTitle(), "demosite", "Неожиданный заголовок вкладки");
        assertEquals(home.getCardsCount(), 6, "На главной должно быть 6 разделов");
        assertTrue(names.contains("Elements"), "Нет раздела Elements: " + names);
        assertTrue(names.contains("Forms"), "Нет раздела Forms: " + names);
    }
}