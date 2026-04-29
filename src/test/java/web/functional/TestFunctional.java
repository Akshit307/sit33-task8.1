package web.functional;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Functional test suite for the STEM Math Game web application.
 * Requires the Spring Boot server to be running at http://127.0.0.1:8080
 * and ChromeDriver to be installed and available on PATH.
 */
public class TestFunctional {

    private WebDriver driver;
    private static final String BASE_URL = "http://127.0.0.1:8080";

    // Valid credentials from LoginService
    private static final String VALID_USER = "ahsan";
    private static final String VALID_PASS = "ahsan_pass";

    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // ── Helper ───────────────────────────────────────────────────

    /**
     * Log in with given credentials and land on the Q1 page (or stay on login if failed).
     */
    private void doLogin(String username, String password) {
        driver.get(BASE_URL + "/login");
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("passwd")).sendKeys(password);
        driver.findElement(By.cssSelector("input[type='submit']")).click();
    }

    /**
     * Fill and submit a math question form on the current page.
     */
    private void submitMathForm(String n1, String n2, String answer) {
        driver.findElement(By.id("number1")).sendKeys(n1);
        driver.findElement(By.id("number2")).sendKeys(n2);
        driver.findElement(By.id("result")).sendKeys(answer);
        driver.findElement(By.cssSelector("input[type='submit']")).click();
    }

    // ── Login Page Tests ─────────────────────────────────────────

    @Test
    public void testLoginPageLoads() {
        driver.get(BASE_URL + "/login");
        Assert.assertTrue(driver.getPageSource().contains("username") ||
                          driver.getCurrentUrl().contains("/login"));
    }

    @Test
    public void testLoginSuccess() {
        doLogin(VALID_USER, VALID_PASS);
        Assert.assertTrue("Should redirect to /q1 after successful login",
                driver.getCurrentUrl().contains("/q1"));
    }

    @Test
    public void testLoginFailure_WrongPassword() {
        doLogin(VALID_USER, "wrongpass");
        Assert.assertTrue("Should stay on /login after wrong password",
                driver.getCurrentUrl().contains("/login"));
    }

    @Test
    public void testLoginFailure_WrongUsername() {
        doLogin("unknown", VALID_PASS);
        Assert.assertTrue("Should stay on /login after wrong username",
                driver.getCurrentUrl().contains("/login"));
    }

    @Test
    public void testLoginFailure_EmptyFields() {
        doLogin("", "");
        Assert.assertTrue("Should stay on /login with empty credentials",
                driver.getCurrentUrl().contains("/login"));
    }

    @Test
    public void testLoginErrorMessageDisplayed() {
        doLogin(VALID_USER, "wrongpass");
        String pageSource = driver.getPageSource();
        Assert.assertTrue("Error message should appear for failed login",
                pageSource.contains("Incorrect credentials."));
    }

    // ── Q1 Addition Tests ────────────────────────────────────────

    @Test
    public void testQ1_CorrectAnswer_NavigatesToQ2() {
        doLogin(VALID_USER, VALID_PASS);
        submitMathForm("3", "4", "7");
        Assert.assertTrue("Correct Q1 answer should navigate to /q2",
                driver.getCurrentUrl().contains("/q2"));
    }

    @Test
    public void testQ1_WrongAnswer_StaysOnQ1() {
        doLogin(VALID_USER, VALID_PASS);
        submitMathForm("3", "4", "99");
        Assert.assertTrue("Wrong Q1 answer should stay on /q1",
                driver.getCurrentUrl().contains("/q1"));
    }

    @Test
    public void testQ1_WrongAnswer_ShowsErrorMessage() {
        doLogin(VALID_USER, VALID_PASS);
        submitMathForm("3", "4", "99");
        String pageSource = driver.getPageSource();
        Assert.assertTrue("Wrong Q1 answer should display error message",
                pageSource.contains("Wrong answer, try again."));
    }

    @Test
    public void testQ1_EmptyInput_ShowsErrorMessage() {
        doLogin(VALID_USER, VALID_PASS);
        submitMathForm("", "", "");
        String pageSource = driver.getPageSource();
        Assert.assertTrue("Empty Q1 input should display invalid input message",
                pageSource.contains("Invalid input") || pageSource.contains("Wrong answer"));
    }

    @Test
    public void testQ1_NonNumericInput_ShowsErrorMessage() {
        doLogin(VALID_USER, VALID_PASS);
        submitMathForm("abc", "xyz", "0");
        String pageSource = driver.getPageSource();
        Assert.assertTrue("Non-numeric Q1 input should display error message",
                pageSource.contains("Invalid input") || pageSource.contains("Wrong answer"));
    }

    // ── Q2 Subtraction Tests ──────────────────────────────────────

    @Test
    public void testQ2_CorrectAnswer_NavigatesToQ3() {
        doLogin(VALID_USER, VALID_PASS);
        // Pass Q1 first
        submitMathForm("3", "4", "7");
        // Now on Q2
        submitMathForm("9", "4", "5");
        Assert.assertTrue("Correct Q2 answer should navigate to /q3",
                driver.getCurrentUrl().contains("/q3"));
    }

    @Test
    public void testQ2_WrongAnswer_StaysOnQ2() {
        doLogin(VALID_USER, VALID_PASS);
        submitMathForm("3", "4", "7");
        submitMathForm("9", "4", "99");
        Assert.assertTrue("Wrong Q2 answer should stay on /q2",
                driver.getCurrentUrl().contains("/q2"));
    }

    @Test
    public void testQ2_WrongAnswer_ShowsErrorMessage() {
        doLogin(VALID_USER, VALID_PASS);
        submitMathForm("3", "4", "7");
        submitMathForm("9", "4", "99");
        String pageSource = driver.getPageSource();
        Assert.assertTrue("Wrong Q2 answer should display error message",
                pageSource.contains("Wrong answer, try again."));
    }

    @Test
    public void testQ2_EmptyInput_ShowsErrorMessage() {
        doLogin(VALID_USER, VALID_PASS);
        submitMathForm("3", "4", "7");
        submitMathForm("", "", "");
        String pageSource = driver.getPageSource();
        Assert.assertTrue("Empty Q2 input should display error message",
                pageSource.contains("Invalid input") || pageSource.contains("Wrong answer"));
    }

    // ── Q3 Multiplication Tests ───────────────────────────────────

    @Test
    public void testQ3_CorrectAnswer_NavigatesToWelcome() {
        doLogin(VALID_USER, VALID_PASS);
        submitMathForm("3", "4", "7");   // Q1
        submitMathForm("9", "4", "5");   // Q2
        submitMathForm("3", "4", "12");  // Q3
        Assert.assertTrue("Correct Q3 answer should return to welcome/root page",
                driver.getCurrentUrl().equals(BASE_URL + "/") ||
                driver.getCurrentUrl().contains("/welcome") ||
                driver.getCurrentUrl().equals(BASE_URL + "/#"));
    }

    @Test
    public void testQ3_WrongAnswer_StaysOnQ3() {
        doLogin(VALID_USER, VALID_PASS);
        submitMathForm("3", "4", "7");
        submitMathForm("9", "4", "5");
        submitMathForm("3", "4", "99");
        Assert.assertTrue("Wrong Q3 answer should stay on /q3",
                driver.getCurrentUrl().contains("/q3"));
    }

    @Test
    public void testQ3_WrongAnswer_ShowsErrorMessage() {
        doLogin(VALID_USER, VALID_PASS);
        submitMathForm("3", "4", "7");
        submitMathForm("9", "4", "5");
        submitMathForm("3", "4", "99");
        String pageSource = driver.getPageSource();
        Assert.assertTrue("Wrong Q3 answer should display error message",
                pageSource.contains("Wrong answer, try again."));
    }

    @Test
    public void testQ3_EmptyInput_ShowsErrorMessage() {
        doLogin(VALID_USER, VALID_PASS);
        submitMathForm("3", "4", "7");
        submitMathForm("9", "4", "5");
        submitMathForm("", "", "");
        String pageSource = driver.getPageSource();
        Assert.assertTrue("Empty Q3 input should display error message",
                pageSource.contains("Invalid input") || pageSource.contains("Wrong answer"));
    }
}
