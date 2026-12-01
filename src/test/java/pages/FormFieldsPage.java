package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class FormFieldsPage extends BasePage {
    private static final String URL = "https://practice-automation.com/form-fields/";

    private final By nameInput = By.cssSelector("input[data-testid='name-input']"); // Локатор строки Имя
    private final By passwordInput = By.cssSelector("input[type='password']"); // Локатор строки пароль
    private final By emailInput = By.cssSelector("[data-testid='email']"); // Локатор строки емаил
    private final By messageInput = By.cssSelector("[data-testid='message']"); // Локатор поля со свободным вводом

    private final By coffeeCheckbox = By.xpath("//input[@type='checkbox' and @value='Coffee']"); //Локатор чекбокса Кофе
    private final By blueRadio = By.xpath("//input[@type='radio' and @data-testid='color2']"); //Локатор кнопки Радио
    private final By automationYesOption = By.cssSelector("[data-testid='automation'] option[value='yes']"); // Локатор выпадающего списка и в нем кнопка YES
    private final By submitButton = By.xpath("//button[@id and text()='Submit']"); // Локатор на кнопку Сабмит

    public FormFieldsPage(WebDriver driver) {
        super(driver);
    }
@Step("Открыть страницу")
    public void open() {
        driver.get(URL);
    }
@Step("Ввод символов в поле Name")
    public void enterName(String name) {
        type(nameInput, name);
    }
@Step("Ввод пароля в поле пароль")
    public void enterPassword(String password) {
        type(passwordInput, password);
    }
@Step("Ввод емаил в поле емаил")
    public void enterEmail(String email) {
        type(emailInput, email);
    }
@Step("Ввод сообщения в свободное поле")
    public void enterMessage(String message) {
        type(messageInput, message);
    }
@Step("Поставить галочку в чекбокс Кофе")
    public void selectCoffee() {
        click(coffeeCheckbox);
    }
@Step("Поставить отметку в радиокнопку Blue")
    public void selectBlueColor() {
        click(blueRadio);
    }
@Step("Выбор значения Yes из списка")
    public void selectAutomationYes() {
        click(automationYesOption);
    }
@Step("Нажатие на кнопку Submit")
    public void clickSubmit() {
        click(submitButton);
    }
@Step("Явное ожидание Алерта и считываение с него текста")
    public String acceptAlert() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent()); // Явное ожидание алерта
        String textAlert = alert.getText(); // Считываем текст с Алерта
        alert.accept(); // Закрываем окно Алерта
        return textAlert;
    }
@Step("Проверка что курсор вернулся в поле Name после клика на кнопку Sumbit. Если поле Name пустое")
    public boolean isNameFocused() {
        return driver.switchTo().activeElement().equals(driver.findElement(nameInput));
    }


}
