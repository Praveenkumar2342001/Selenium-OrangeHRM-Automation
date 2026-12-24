
package in.tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import in.page.Login;
import in.page.Pim;

public class PIMTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
      

        System.out.println("Current URL: " + driver.getCurrentUrl());
        System.out.println("Page Title: " + driver.getTitle());
    }
//
//    @Test
//    public void addEmployeeTest() {
//
//        Login login = new Login(driver);
//
//        login.loginToApplication("Admin", "admin123");
//
//     Pim pim = new Pim(driver);
//
//        pim.clickPimMenu();
//
//        pim.clickAddButton();
//
//        pim.enterFirstName("Praveen");
//
//        pim.enterLastName("Kumar");
//
//        pim.clickSaveButton();
//
//        String actualMessage = pim.getSaveSuccessMessage();
//
//        Assert.assertTrue(
//            actualMessage.toLowerCase().contains("success"),
//            "Employee was not saved. Actual message: " + actualMessage
//        );
//
//        System.out.println("Employee created and verified successfully");
//    }
//    @Test
//    public void employeeListPageTest() {
//
//        Login login = new Login(driver);
//        login.loginToApplication("Admin", "admin123");
//
//        Pim pim = new Pim(driver);
//
//        pim.clickPimMenu();
//
//        pim.clickEmployeeList();
//
//        Assert.assertTrue(
//            driver.getCurrentUrl().contains("/pim/viewEmployeeList"),
//            "Employee List page did not open"
//        );
//
//        System.out.println("Employee List page opened successfully");
//    }
//    @Test
//    public void searchEmployeeTest() {
//
//        Login login = new Login(driver);
//
//        login.loginToApplication("Admin", "admin123");
//
//        Pim pim = new Pim(driver);
//
//        pim.clickPimMenu();
//
//        pim.clickEmployeeList();
//
//        // Search employee
//        pim.searchEmployee("Praveen");
//
//        // Verify employee record
//        Assert.assertTrue(
//            pim.isEmployeePresent("Praveen", "Kumar"),
//            "Employee Praveen Kumar was not found"
//        );
//
//        System.out.println("Employee Praveen Kumar found successfully");
//    }

@Test
public void editEmployeeTest() {

    // Step 1: Login
    Login login = new Login(driver);
    login.loginToApplication("Admin", "admin123");

    // Step 2: Create PIM object
    Pim pim = new Pim(driver);

    // Step 3: Navigate to PIM
    pim.clickPimMenu();

    // Step 4: Open Employee List
    pim.clickEmployeeList();

    // Step 5: Search existing employee
    pim.searchEmployee("Praveen");

    // Step 6: Click Edit for Praveen Kumar
    pim.clickEditEmployee("Praveen", "Kumar");

    // Step 7: Update employee last name
    pim.updateLastName("KumarUpdated");

    // Step 8: Save changes
    pim.clickSaveButton();

    // Step 9: Verify success message
    String actualMessage = pim.getSaveSuccessMessage();

    Assert.assertTrue(
        actualMessage.toLowerCase().contains("success"),
        "Employee update failed. Actual message: " + actualMessage
    );

    // Step 10: Navigate back to Employee List
    pim.clickEmployeeList();

    // Step 11: Search updated employee
    pim.searchEmployee("Praveen");

    // Step 12: Verify updated employee record
    Assert.assertTrue(
        pim.isEmployeePresent("Praveen", "KumarUpdated"),
        "Updated employee record was not found"
    );

    System.out.println("Employee details updated and verified successfully");
}

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
