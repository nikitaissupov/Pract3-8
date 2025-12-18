package org.example.test1;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest {
    private WebDriver driver;

    @BeforeEach
    void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @AfterEach
    void tearDown() {
        if (driver != null)
            driver.quit();
    }

    @Test
    void loginAndLogoutTest() {
        driver.get("http://localhost:8082/login/user");
        driver.findElement(By.name("username")).sendKeys("admin@yandex.ru");
        driver.findElement(By.name("password")).sendKeys("admin_password");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        assertTrue(driver.getCurrentUrl().contains("/swagger-ui"));
        driver.findElement(By.linkText("Выйти")).click();
        assertTrue(driver.getCurrentUrl().contains("Swagger UI"));
    }
}
