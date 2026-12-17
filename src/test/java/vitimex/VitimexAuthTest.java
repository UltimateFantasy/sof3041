package vitimex;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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
    private final String email = "sof3041." + System.currentTimeMillis() + "@mailinator.com";
    private final String password = "Test@123456";

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeAll
    void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @Test
    @Order(1)
    void testRegister() {
        driver.get(URL + "/account/register?cu=1");
        WebElement form = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("create_customer")));
        form.findElement(By.id("last_name")).sendKeys("Nguyen");
        form.findElement(By.id("first_name")).sendKeys("Van A");
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", form.findElement(By.id("radio2")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1];", form.findElement(By.id("birthday")), "01/15/2003");
        form.findElement(By.id("email")).sendKeys(email);
        form.findElement(By.id("password")).sendKeys(password);
        form.findElement(By.cssSelector("input[type='submit'][value='Đăng ký']")).click();
        assertNotNull(driver.getCurrentUrl());
    }

    @Test
    @Order(2)
    void testLogin() {
        driver.get(URL + "/account/logout");
        driver.get(URL + "/account/login?cu=1");
        WebElement form = wait.until(d -> d.findElements(By.id("customer_login")).stream()
                .filter(WebElement::isDisplayed).findFirst().orElse(null));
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
