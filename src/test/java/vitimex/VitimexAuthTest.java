package vitimex;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class VitimexAuthTest {

    private static final String URL = "https://vitimex.com.vn";
    private final String email = "sof3041_" + System.currentTimeMillis() + "@gmail.com";
    private final String password = "Test@123456";

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeAll
    void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    @Order(1)
    void testRegister() {
        driver.get(URL + "/account/register");
        WebElement form = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("create_customer")));
        form.findElement(By.id("last_name")).sendKeys("Nguyen");
        form.findElement(By.id("first_name")).sendKeys("Van A");
        form.findElement(By.id("email")).sendKeys(email);
        form.findElement(By.id("password")).sendKeys(password);
        form.findElement(By.cssSelector("input[type='submit']")).click();
        assertNotNull(driver.getCurrentUrl());
    }

    @Test
    @Order(2)
    void testLogin() {
        driver.get(URL + "/account/logout");
        driver.get(URL + "/account/login");
        WebElement form = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("customer_login")));
        form.findElement(By.id("customer_email")).sendKeys(email);
        form.findElement(By.id("customer_password")).sendKeys(password);
        form.findElement(By.cssSelector("input.btn-signin")).click();
        assertNotNull(driver.getCurrentUrl());
    }

    @AfterAll
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
