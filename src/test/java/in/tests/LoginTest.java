
package in.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;

import in.page.Login;

public class LoginTest {

    WebDriver driver;

    WebDriverWait wait;

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        System.out.println("Current URL: " + driver.getCurrentUrl());

        System.out.println("Page Title: " + driver.getTitle());
    }


    // Test 1: Valid Login
    @Test(enabled = false)
    public void validLoginTest() {

        Login login = new Login(driver);

        login.loginToApplication("Admin", "admin123");

        WebElement dashboard = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h6[text()='Dashboard']")
            )
        );

        Assert.assertTrue(
            dashboard.isDisplayed(),
            "Dashboard was not displayed"
        );

        System.out.println("Valid Login Test Passed");
    }


    // Test 2: Invalid Login
    @Test(enabled = false)
    public void invalidLoginTest() {

        Login login = new Login(driver);

        login.loginToApplication("Admin", "wrong123");

        WebElement errorMessage = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[contains(@class,'oxd-alert-content-text')]")
            )
        );

        Assert.assertEquals(
            errorMessage.getText(),
            "Invalid credentials",
            "Invalid login error message does not match"
        );

        System.out.println("Invalid Login Test Passed");
    }


    // Test 3: Empty Fields
    @Test(enabled = false)
    public void emptyFieldsTest() {

        Login login = new Login(driver);

        login.clickLogin();

        WebElement usernameError = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("(//span[text()='Required'])[1]")
            )
        );

        WebElement passwordError = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("(//span[text()='Required'])[2]")
            )
        );

        Assert.assertTrue(usernameError.isDisplayed());

        Assert.assertTrue(passwordError.isDisplayed());

        System.out.println("Empty Fields Test Passed");
    }


    // Test 4: Logout
    @Test(enabled = false)
    public void logoutTest() {

        Login login = new Login(driver);

        login.loginToApplication("Admin", "admin123");

        // Wait for Dashboard
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h6[text()='Dashboard']")
            )
        );

        // Click Profile Dropdown
        WebElement profileDropdown = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//p[contains(@class,'oxd-userdropdown-name')]")
            )
        );

        profileDropdown.click();

        // Click Logout
        WebElement logout = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//a[text()='Logout']")
            )
        );

        logout.click();

        // Verify Login Page
        WebElement username = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.name("username")
            )
        );

        Assert.assertTrue(
            username.isDisplayed(),
            "Logout failed. Login page was not displayed"
        );

        System.out.println("Logout Test Passed");
    }


    @AfterMethod
    public void tearDown() {

        if (driver != null) {

            driver.quit();
        }
    }

}
