
package in.tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import in.page.Login;
import in.page.Dashboard;

public class DashboardTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get(
            "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
        );

        wait = new WebDriverWait(
            driver, Duration.ofSeconds(20)
        );

        System.out.println("Current URL: " +
            driver.getCurrentUrl());

        System.out.println("Page Title: " +
            driver.getTitle());
    }

    // Test 1: Dashboard Loading
    @Test
    public void dashboardLoadingTest() {

        Login login = new Login(driver);

        login.loginToApplication(
            "Admin", "admin123"
        );

        Dashboard dashboard = new Dashboard(driver);

        dashboard.waitForDashboard();

        Assert.assertTrue(
            dashboard.isDashboardDisplayed(),
            "Dashboard was not displayed"
        );

        Assert.assertTrue(
            driver.getCurrentUrl().contains("/dashboard"),
            "Dashboard URL is incorrect"
        );

        System.out.println(
            "Dashboard Loading Test Passed"
        );
    }

    // Test 2: Dashboard Widgets

@Test
public void dashboardWidgetsTest() {

    Login login = new Login(driver);

    login.loginToApplication("Admin", "admin123");

    Dashboard dashboard = new Dashboard(driver);

    dashboard.waitForDashboard();

    Assert.assertTrue(
        dashboard.areWidgetsDisplayed(),
        "Dashboard widgets were not displayed"
    );

    List<WebElement> widgets =
        dashboard.getDashboardWidgets();

    List<WebElement> titles =
        dashboard.getWidgetTitles();

    System.out.println(
        "Total Dashboard Widgets: " + widgets.size()
    );

    for (WebElement title : titles) {

        System.out.println(
            "Widget Name: " + title.getText()
        );
    }

    Assert.assertEquals(
        widgets.size(),
        titles.size(),
        "Widget count and widget title count do not match"
    );

    System.out.println(
        "Dashboard Widgets Test Passed"
    );
}


    // Test 3: Dashboard Navigation
    @Test
    public void dashboardNavigationTest() {

        Login login = new Login(driver);

        login.loginToApplication(
            "Admin", "admin123"
        );

        Dashboard dashboard = new Dashboard(driver);

        dashboard.waitForDashboard();

        dashboard.clickPimMenu();

        Assert.assertTrue(
            dashboard.isPimPageDisplayed(),
            "PIM page navigation failed"
        );

        Assert.assertTrue(
            driver.getCurrentUrl().contains("/pim"),
            "PIM URL is incorrect"
        );

        System.out.println(
            "Dashboard Navigation Test Passed"
        );
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {

            driver.quit();
        }
    }

}
