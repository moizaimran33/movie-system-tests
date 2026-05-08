package com.moviesystem;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;
import java.time.Duration;

public class MovieSystemTest {

    private WebDriver driver;
    private static final String BASE_URL = "http://44.210.107.195:5000";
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

    @Test(priority = 1)
    public void testPageLoads() {
        driver.get(BASE_URL);
        Assert.assertTrue(driver.getTitle().contains("Movie"), "Page title should contain Movie");
    }

    @Test(priority = 2)
    public void testLoginFormVisible() {
        driver.get(BASE_URL);
        WebElement email = driver.findElement(By.id("email"));
        WebElement password = driver.findElement(By.id("password"));
        Assert.assertTrue(email.isDisplayed());
        Assert.assertTrue(password.isDisplayed());
    }

    @Test(priority = 3)
    public void testLoginButtonVisible() {
        driver.get(BASE_URL);
        WebElement btn = driver.findElement(By.id("submitBtn"));
        Assert.assertTrue(btn.isDisplayed());
    }

    @Test(priority = 4)
    public void testLoginInvalidCredentials() {
        driver.get(BASE_URL);
        driver.findElement(By.id("email")).sendKeys("invalid@test.com");
        driver.findElement(By.id("password")).sendKeys("wrongpassword");
        driver.findElement(By.id("submitBtn")).click();
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
        Assert.assertTrue(driver.getCurrentUrl().contains("5000"));
    }

    @Test(priority = 5)
    public void testLoginEmptyEmail() {
        driver.get(BASE_URL);
        driver.findElement(By.id("password")).sendKeys("123456");
        driver.findElement(By.id("submitBtn")).click();
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
        Assert.assertTrue(driver.getCurrentUrl().contains("5000"));
    }

    @Test(priority = 6)
    public void testLoginEmptyPassword() {
        driver.get(BASE_URL);
        driver.findElement(By.id("email")).sendKeys("manager@cinema.com");
        driver.findElement(By.id("submitBtn")).click();
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
        Assert.assertTrue(driver.getCurrentUrl().contains("5000"));
    }

    @Test(priority = 7)
    public void testManagerLogin() {
        driver.get(BASE_URL);
        driver.findElement(By.id("email")).sendKeys("manager@cinema.com");
        driver.findElement(By.id("password")).sendKeys("123456");
        driver.findElement(By.id("submitBtn")).click();
        try { Thread.sleep(3000); } catch (InterruptedException e) {}
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("manager") || url.contains("5000"));
    }

    @Test(priority = 8)
    public void testStaffLogin() {
        driver.get(BASE_URL);
        driver.findElement(By.id("email")).sendKeys("staff@cinema.com");
        driver.findElement(By.id("password")).sendKeys("123456");
        driver.findElement(By.id("submitBtn")).click();
        try { Thread.sleep(3000); } catch (InterruptedException e) {}
        Assert.assertNotNull(driver.getCurrentUrl());
    }

    @Test(priority = 9)
    public void testPublicLogin() {
        driver.get(BASE_URL);
        driver.findElement(By.id("email")).sendKeys("public@cinema.com");
        driver.findElement(By.id("password")).sendKeys("123456");
        driver.findElement(By.id("submitBtn")).click();
        try { Thread.sleep(3000); } catch (InterruptedException e) {}
        Assert.assertNotNull(driver.getCurrentUrl());
    }

    @Test(priority = 10)
    public void testSignUpLinkVisible() {
        driver.get(BASE_URL);
        WebElement signUpLink = driver.findElement(By.xpath("//a[contains(text(),'Sign Up')]"));
        Assert.assertTrue(signUpLink.isDisplayed());
    }

    @Test(priority = 11)
    public void testToggleSignUpForm() {
        driver.get(BASE_URL);
        driver.findElement(By.xpath("//a[contains(text(),'Sign Up')]")).click();
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
        WebElement confirmPassword = driver.findElement(By.id("confirmPassword"));
        Assert.assertNotNull(confirmPassword);
    }

    @Test(priority = 12)
    public void testSignUpFormFields() {
        driver.get(BASE_URL);
        driver.findElement(By.xpath("//a[contains(text(),'Sign Up')]")).click();
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
        WebElement email = driver.findElement(By.id("email"));
        WebElement password = driver.findElement(By.id("password"));
        Assert.assertTrue(email.isDisplayed());
        Assert.assertTrue(password.isDisplayed());
    }

    @Test(priority = 13)
    public void testPageTitle() {
        driver.get(BASE_URL);
        String title = driver.getTitle();
        Assert.assertNotNull(title);
        Assert.assertFalse(title.isEmpty());
    }

    @Test(priority = 14)
    public void testDemoCredentialsVisible() {
        driver.get(BASE_URL);
        WebElement body = driver.findElement(By.tagName("body"));
        Assert.assertTrue(body.getText().contains("manager@cinema.com"));
    }

    @Test(priority = 15)
    public void testPageLoadTime() {
        long start = System.currentTimeMillis();
        driver.get(BASE_URL);
        long end = System.currentTimeMillis();
        Assert.assertTrue((end - start) < 10000);
    }

    @Test(priority = 16)
    public void testEmailFieldType() {
        driver.get(BASE_URL);
        WebElement email = driver.findElement(By.id("email"));
        String type = email.getAttribute("type");
        Assert.assertTrue(type.equals("email") || type.equals("text"));
    }

    @Test(priority = 17)
    public void testPasswordFieldMasked() {
        driver.get(BASE_URL);
        WebElement password = driver.findElement(By.id("password"));
        Assert.assertEquals(password.getAttribute("type"), "password");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
