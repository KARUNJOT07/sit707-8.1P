package web.service;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class TestFunctional {

    private static final String BASE = "http://127.0.0.1:8080";
    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "/opt/homebrew/bin/chromedriver");
        driver = new ChromeDriver();
        // Selenium 3.x constructor: takes seconds as long
        wait = new WebDriverWait(driver, 5);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Wait until the URL ends with the given path. */
    private void waitForUrlEndsWith(final String path) {
        wait.until(new java.util.function.Function<WebDriver, Boolean>() {
            public Boolean apply(WebDriver d) {
                return d.getCurrentUrl().endsWith(path);
            }
        });
    }

    /** Helper: log in with valid credentials and wait for redirect to /q1. */
    private void doLogin() {
        driver.get(BASE + "/login");
        driver.findElement(By.name("username")).sendKeys("ahsan");
        driver.findElement(By.name("passwd")).sendKeys("ahsan_pass");
        driver.findElement(By.cssSelector("input[type='submit']")).click();
        waitForUrlEndsWith("/q1");
    }

    /** Helper: submit a Q1 / Q2 / Q3 form. */
    private void submitAnswer(String n1, String n2, String answer) {
        driver.findElement(By.name("number1")).sendKeys(n1);
        driver.findElement(By.name("number2")).sendKeys(n2);
        driver.findElement(By.name("result")).sendKeys(answer);
        driver.findElement(By.cssSelector("input[type='submit']")).click();
    }

    @Test
    public void test01_LoginSuccess() {
        doLogin();
        Assert.assertTrue("Should land on /q1",
                driver.getCurrentUrl().endsWith("/q1"));
    }

    @Test
    public void test02_LoginFailure() {
        driver.get(BASE + "/login");
        driver.findElement(By.name("username")).sendKeys("wrong");
        driver.findElement(By.name("passwd")).sendKeys("wrong");
        driver.findElement(By.cssSelector("input[type='submit']")).click();
        wait.until(ExpectedConditions.urlContains("/login"));
        Assert.assertTrue("Should stay on /login",
                driver.getCurrentUrl().endsWith("/login"));
    }

    @Test
    public void test03_Q1CorrectGoesToQ2() {
        doLogin();
        submitAnswer("2", "3", "5");
        waitForUrlEndsWith("/q2");
        Assert.assertTrue("Correct Q1 should go to /q2",
                driver.getCurrentUrl().endsWith("/q2"));
    }

    @Test
    public void test04_Q1WrongStaysOnQ1() {
        doLogin();
        submitAnswer("2", "3", "10");
        waitForUrlEndsWith("/q1");
        Assert.assertTrue("Wrong Q1 should stay on /q1",
                driver.getCurrentUrl().endsWith("/q1"));
    }

    @Test
    public void test05_Q1EmptyDoesNotCrash() {
        doLogin();
        submitAnswer("", "", "");
        waitForUrlEndsWith("/q1");
        Assert.assertTrue("Empty input should not crash",
                driver.getCurrentUrl().endsWith("/q1"));
        Assert.assertFalse("No whitelabel error",
                driver.getPageSource().contains("Whitelabel Error Page"));
    }

    @Test
    public void test06_Q2CorrectGoesToQ3() {
        doLogin();
        submitAnswer("2", "3", "5");      // Q1
        waitForUrlEndsWith("/q2");
        submitAnswer("10", "4", "6");     // Q2
        waitForUrlEndsWith("/q3");
        Assert.assertTrue("Correct Q2 should go to /q3",
                driver.getCurrentUrl().endsWith("/q3"));
    }

    @Test
    public void test07_Q3CorrectCompletes() {
        doLogin();
        submitAnswer("2", "3", "5");      // Q1
        waitForUrlEndsWith("/q2");
        submitAnswer("10", "4", "6");     // Q2
        waitForUrlEndsWith("/q3");
        submitAnswer("3", "4", "12");     // Q3
        wait.until(new java.util.function.Function<WebDriver, Boolean>() {
            public Boolean apply(WebDriver d) {
                String u = d.getCurrentUrl();
                return u.equals(BASE + "/") || u.equals(BASE);
            }
        });
        String url = driver.getCurrentUrl();
        Assert.assertTrue("Should redirect to welcome page after Q3",
                url.equals(BASE + "/") || url.equals(BASE));
    }

    @Test
    public void test08_Q3WrongStays() {
        doLogin();
        submitAnswer("2", "3", "5");      // Q1
        waitForUrlEndsWith("/q2");
        submitAnswer("10", "4", "6");     // Q2
        waitForUrlEndsWith("/q3");
        submitAnswer("3", "4", "99");     // Wrong Q3
        waitForUrlEndsWith("/q3");
        Assert.assertTrue("Wrong Q3 should stay on /q3",
                driver.getCurrentUrl().endsWith("/q3"));
    }
}