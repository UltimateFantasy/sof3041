package vitimex;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class VitimexAuthTest {

    private static final String BASE_URL = "https://vitimex.com.vn";
    private final String email = "sof3041." + System.currentTimeMillis() + "@mailinator.com";
    private final String password = "Test@123456";

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeAll
    void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", List.of("enable-automation"));
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @Test
    @Order(1)
    void testRegister() {
        driver.get(BASE_URL + "/account/register?cu=1");
        WebElement form = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("create_customer")));
        form.findElement(By.id("last_name")).sendKeys("Nguyen");
        form.findElement(By.id("first_name")).sendKeys("Van Test");
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", form.findElement(By.id("radio2")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1];", form.findElement(By.id("birthday")), "01/15/2003");
        form.findElement(By.id("email")).sendKeys(email);
        form.findElement(By.id("password")).sendKeys(password);
        wait.until(d -> {
            String token = form.findElement(By.name("g-recaptcha-response")).getDomProperty("value");
            return token != null && !token.isEmpty();
        });
        form.findElement(By.cssSelector("input[type='submit'][value='Đăng ký']")).click();
        wait.until(ExpectedConditions.stalenessOf(form));
        assertTrue(driver.findElements(By.id("create_customer")).isEmpty());
    }

    @Test
    @Order(2)
    void testLoginAgain() {
        driver.get(BASE_URL + "/account/logout");
        driver.get(BASE_URL + "/account/login");
        WebElement form = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("customer_login")));
        form.findElement(By.id("customer_email")).sendKeys(email);
        form.findElement(By.id("customer_password")).sendKeys(password);
        form.findElement(By.cssSelector("input.btn-signin")).click();
        wait.until(ExpectedConditions.stalenessOf(form));
        driver.get(BASE_URL + "/account");
        assertFalse(driver.getCurrentUrl().contains("/account/login"));
    }

    @AfterAll
    void tearDown() {
        if (driver != null) driver.quit();
    }
}
