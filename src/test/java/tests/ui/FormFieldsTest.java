package tests.ui;

import org.junit.jupiter.api.Test;
import pages.FormFieldsPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FormFieldsTest extends BaseTest {

    @Test
    void openPageAndCheckTitle() {
        FormFieldsPage formPage = new FormFieldsPage(driver);
        formPage.open();
        assertEquals("Form Fields | Practice Automation", driver.getTitle());
    }


    @Test
    void submitFilledForm() {
        FormFieldsPage formPage = new FormFieldsPage(driver);
        String name = "Denis";
        String password = "qwerty123";
        String email = "den@test.ru";
        String message = "Тестовый запрос";

        formPage.open();
        formPage.enterName(name);
        formPage.enterPassword(password);
        formPage.selectCoffee();
        formPage.selectBlueColor();
        formPage.selectAutomationYes();
        formPage.enterEmail(email);
        formPage.enterMessage(message);
        formPage.clickSubmit();

        String alertText = formPage.acceptAlert();
        assertEquals("Message received!", alertText);
    }

    @Test
    void checkName() {
        FormFieldsPage formPage = new FormFieldsPage(driver);
        formPage.open();
        formPage.clickSubmit();
        formPage.isNameFocused();
        assertTrue(formPage.isNameFocused(), "При пустом поле Name и при нажатии на Submit, курсор должен оказать в Name");
    }

//    @Test
//    void submitForm() {
//        driver.get("https://practice-automation.com/form-fields/");
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        String name = "Denis";
//        String password = "qwerty123";
//        String email = "den@test.ru";
//        String message = "Тестовый запрос";
//
//        driver.findElement(By.cssSelector("input[data-testid='name-input']")).sendKeys(name); // Вводим имя
//        driver.findElement(By.cssSelector("input[type='password']")).sendKeys(password); // Вводим пароль
//        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='checkbox' and @value='Coffee']"))).click(); // Ожидаем и отмечаем чекбокс Кофе
//        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='radio' and @data-testid='color2']"))).click(); // Ожидаем и отмечаем радиокнопку Blue
//
//        WebElement list = driver.findElement(By.cssSelector("[data-testid='automation']"));// Находим выпадающий список
//        list.findElement(By.cssSelector("option[value='yes']")).click(); // Находим пункт YES в выпавшем списке
//
//        driver.findElement(By.cssSelector("[data-testid='email']")).sendKeys(email); // Заполняем емаил
//        driver.findElement(By.cssSelector("[data-testid='message']")).sendKeys(message); // Вводим текст в свободное поле
//        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id and text()='Submit']"))).click(); // Ждём и кликаем Submit;
//
//
//        Alert alert = wait.until(ExpectedConditions.alertIsPresent()); // Создаем явное ожидание алерта
//        String textAlert = alert.getText(); // Считываем текст с Алерта
//        alert.accept(); // Закрываем окно Алерта
//        System.out.println(textAlert);
//        assertEquals("Message received!", textAlert); // Проверка, что соответствия ожидаемого текста фактическому
//
//    }

}
