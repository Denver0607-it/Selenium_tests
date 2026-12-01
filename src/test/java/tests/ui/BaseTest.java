package tests.ui;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BaseTest {
    protected WebDriver driver;


    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-smooth-scrolling"); // Отключение анимации прокрутки
        options.addArguments("--headless", "--window-size=1920,1080");
        driver = new ChromeDriver(options);

    }


    @AfterEach
    void closeBrowser() {
        driver.quit();
    }


}



