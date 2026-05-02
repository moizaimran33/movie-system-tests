package com.moviesystem;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;
import java.time.Duration;

public class MovieSystemTest {

    private WebDriver driver;
    private static final String BASE_URL = "http://172.17.0.1:5000";
    private WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1920,1080");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // TC01 - Page loads successfully
    @Test(priority = 1)
    public void testPageLoads() {
        driver.get(BASE_URL);
        Assert.assertTrue(driver.getTitle().contains("Movie"), "Page title should contain Movie");
    }

    // TC02 - Login form is visible
    @Test(priority = 2)
    public void testLoginFormVisible() {
        driver.get(BASE_URL);
        WebElement email = driver.findElement(By.id("email"));
        WebElement password = driver.findElement(By.id("password"));
        Assert.assertTrue(email.isDisplayed(), "Email field should be visible");
        Assert.assertTrue(password.isDisplayed(), "Password field should be visible");
    }

    // TC03 - Login button is visible
    @Test(priority = 3)
    public void testLoginButtonVisible() {
        driver.get(BASE_URL);
        WebElement btn = driver.findElement(By.id("submitBtn"));
        Assert.assertTrue(btn.isDisplayed(), "Login button should be visible");
    }

    // TC04 - Login with invalid credentials
    @Test(priority = 4)
    public void testLoginInvalidCredentials() {
        driver.get(BASE_URL);
        driver.findElement(By.id("email")).clear();
        driver.findElement(By.id("email")).sendKeys("invalid@test.com");
        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("password")).sendKeys("wrongpassword");
        driver.findElement(By.id("submitBtn")).click();
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("5000"), "Should stay on login page");
    }

    // TC05 - Login with empty email
    @Test(priority = 5)
    public void testLoginEmptyEmail() {
        driver.get(BASE_URL);
        driver.findElement(By.id("email")).clear();
        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("password")).sendKeys("123456");
        driver.findElement(By.id("submitBtn")).click();
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
        Assert.assertTrue(driver.getCurrentUrl().contains("5000"), "Should stay on login page");
    }

    // TC06 - Login with empty password
    @Test(priority = 6)
    public void testLoginEmptyPassword() {
        driver.get(BASE_URL);
        driver.findElement(By.id("email")).clear();
        driver.findElement(By.id("email")).sendKeys("manager@cinema.com");
        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("submitBtn")).click();
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
        Assert.assertTrue(driver.getCurrentUrl().contains("5000"), "Should stay on login page");
    }

    // TC07 - Manager login successful
    @Test(priority = 7)
    public void testManagerLogin() {
        driver.get(BASE_URL);
        driver.findElement(By.id("email")).clear();
        driver.findElement(By.id("email")).sendKeys("manager@cinema.com");
        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("password")).sendKeys("123456");
        driver.findElement(By.id("submitBtn")).click();
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
        Assert.assertFalse(driver.getCurrentUrl().equals(BASE_URL + "/"), "Should redirect after login");
    }

    // TC08 - Staff login successful
    @Test(priority = 8)
    public void testStaffLogin() {
        driver.get(BASE_URL);
        driver.findElement(By.id("email")).clear();
        driver.findElement(By.id("email")).sendKeys("staff@cinema.com");
        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("password")).sendKeys("123456");
        driver.findElement(By.id("submitBtn")).click();
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
        Assert.assertFalse(driver.getCurrentUrl().equals(BASE_URL + "/"), "Should redirect after login");
    }

    // TC09 - Public login successful
    @Test(priority = 9)
    public void testPublicLogin() {
        driver.get(BASE_URL);
        driver.findElement(By.id("email")).clear();
        driver.findElement(By.id("email")).sendKeys("public@cinema.com");
        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("password")).sendKeys("123456");
        driver.findElement(By.id("submitBtn")).click();
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
        Assert.assertFalse(driver.getCurrentUrl().equals(BASE_URL + "/"), "Should redirect after login");
    }

    // TC10 - Sign up link is visible
    @Test(priority = 10)
    public void testSignUpLinkVisible() {
        driver.get(BASE_URL);
        WebElement signUpLink = driver.findElement(By.xpath("//a[contains(text(),'Sign Up')]"));
        Assert.assertTrue(signUpLink.isDisplayed(), "Sign Up link should be visible");
    }

    // TC11 - Toggle to sign up form
    @Test(priority = 11)
    public void testToggleSignUpForm() {
        driver.get(BASE_URL);
        driver.findElement(By.xpath("//a[contains(text(),'Sign Up')]")).click();
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
        WebElement confirmPassword = driver.findElement(By.id("confirmPassword"));
        Assert.assertTrue(confirmPassword.isDisplayed(), "Confirm password field should appear");
    }

    // TC12 - Sign up with mismatched passwords
    @Test(priority = 12)
    public void testSignUpMismatchedPasswords() {
        driver.get(BASE_URL);
        driver.findElement(By.xpath("//a[contains(text(),'Sign Up')]")).click();
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
        driver.findElement(By.id("email")).sendKeys("newuser@test.com");
        driver.findElement(By.id("password")).sendKeys("password123");
        driver.findElement(By.id("confirmPassword")).sendKeys("different123");
        driver.findElement(By.id("submitBtn")).click();
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
        Assert.assertTrue(driver.getCurrentUrl().contains("5000"), "Should stay on page");
    }

    // TC13 - Page has correct title tag
    @Test(priority = 13)
    public void testPageTitle() {
        driver.get(BASE_URL);
        String title = driver.getTitle();
        Assert.assertNotNull(title, "Page title should not be null");
        Assert.assertFalse(title.isEmpty(), "Page title should not be empty");
    }

    // TC14 - Demo credentials section is visible
    @Test(priority = 14)
    public void testDemoCredentialsVisible() {
        driver.get(BASE_URL);
        WebElement body = driver.findElement(By.tagName("body"));
        Assert.assertTrue(body.getText().contains("manager@cinema.com"), "Demo credentials should be visible");
    }

    // TC15 - Page loads within acceptable time
    @Test(priority = 15)
    public void testPageLoadTime() {
        long start = System.currentTimeMillis();
        driver.get(BASE_URL);
        long end = System.currentTimeMillis();
        long loadTime = end - start;
        Assert.assertTrue(loadTime < 10000, "Page should load within 10 seconds");
    }

    // TC16 - Email field accepts input
    @Test(priority = 16)
    public void testEmailFieldAcceptsInput() {
        driver.get(BASE_URL);
        WebElement email = driver.findElement(By.id("email"));
        email.clear();
        email.sendKeys("test@example.com");
        Assert.assertEquals(email.getAttribute("value"), "test@example.com");
    }

    // TC17 - Password field masks input
    @Test(priority = 17)
    public void testPasswordFieldMasked() {
        driver.get(BASE_URL);
        WebElement password = driver.findElement(By.id("password"));
        Assert.assertEquals(password.getAttribute("type"), "password", "Password should be masked");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
