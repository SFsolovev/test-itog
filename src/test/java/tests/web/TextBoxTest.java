package tests.web;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.web.TextBoxPage;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class TextBoxTest extends BaseTest {

    @Test(description = "Заполнение формы Text Box: введённые данные отображаются в результате")
    public void submittedDataIsShown() {
        String name = "Ivan Petrov";
        String email = "ivan.petrov@example.com";
        String current = "Moscow, Tverskaya 1";
        String permanent = "Kazan, Baumana 5";

        TextBoxPage page = new TextBoxPage(driver).open()
                .fillForm(name, email, current, permanent)
                .submit();

        // SoftAssert проверяет все поля и только потом сообщает обо всех ошибках сразу
        SoftAssert soft = new SoftAssert();
        soft.assertTrue(page.getOutputName().contains(name), "Name: " + page.getOutputName());
        soft.assertTrue(page.getOutputEmail().contains(email), "Email: " + page.getOutputEmail());
        soft.assertTrue(page.getOutputCurrentAddress().contains(current),
                "Current address: " + page.getOutputCurrentAddress());
        soft.assertTrue(page.getOutputPermanentAddress().contains(permanent),
                "Permanent address: " + page.getOutputPermanentAddress());
        soft.assertAll();
    }

    @Test(description = "Неверный email: поле подсвечено ошибкой, результат не показан")
    public void invalidEmailIsHighlighted() {
        TextBoxPage page = new TextBoxPage(driver).open()
                .fillForm("Ivan Petrov", "not-an-email", "Moscow", "Kazan")
                .submit();

        assertTrue(page.isEmailMarkedAsError(), "Поле email не подсвечено как ошибочное");
        assertFalse(page.isOutputShown(), "Результат не должен показываться при неверном email");
    }
}