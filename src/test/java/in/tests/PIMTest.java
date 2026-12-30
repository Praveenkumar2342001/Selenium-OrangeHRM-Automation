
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
   @Test(enabled = false)
    public void addEmployeeTest() {

        Login login = new Login(driver);

        login.loginToApplication("Admin", "admin123");

     Pim pim = new Pim(driver);

        pim.clickPimMenu();

        pim.clickAddButton();

        pim.enterFirstName("Praveen");

        pim.enterLastName("Kumar");

        pim.clickSaveButton();

        String actualMessage = pim.getSaveSuccessMessage();

        Assert.assertTrue(
            actualMessage.toLowerCase().contains("success"),
            "Employee was not saved. Actual message: " + actualMessage
        );

        System.out.println("Employee created and verified successfully");
    }
   @Test(enabled = false)
    public void employeeListPageTest() {

        Login login = new Login(driver);
        login.loginToApplication("Admin", "admin123");

        Pim pim = new Pim(driver);

        pim.clickPimMenu();

        pim.clickEmployeeList();

        Assert.assertTrue(
            driver.getCurrentUrl().contains("/pim/viewEmployeeList"),
            "Employee List page did not open"
        );

        System.out.println("Employee List page opened successfully");
    }
    @Test(enabled = false)
    public void searchEmployeeTest() {

        Login login = new Login(driver);

        login.loginToApplication("Admin", "admin123");

        Pim pim = new Pim(driver);

        pim.clickPimMenu();

        pim.clickEmployeeList();

        // Search employee
        pim.searchEmployee("Praveen");

        // Verify employee record
        Assert.assertTrue(
            pim.isEmployeePresent("Praveen", "Kumar"),
            "Employee Praveen Kumar was not found"
        );

        System.out.println("Employee Praveen Kumar found successfully");
    }

@Test(enabled = false)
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

@Test(enabled = false)
public void employeeDetailsTest() {

    // Step 1: Login
    Login login = new Login(driver);

    login.loginToApplication("Admin", "admin123");

    // Step 2: Create PIM object
    Pim pim = new Pim(driver);

    // Step 3: Navigate to PIM
    pim.clickPimMenu();

    // Step 4: Open Employee List
    pim.clickEmployeeList();

    // Step 5: Search Employee
    pim.searchEmployee("Praveen");

    // Step 6: Open Employee Record
    pim.clickEditEmployee("Praveen", "Kumar");

    // Step 7: Get Employee Personal Information
    String actualFirstName = pim.getEmployeeFirstName();

    String actualLastName = pim.getEmployeeLastName();

    // Step 8: Verify First Name
    Assert.assertEquals(
        actualFirstName,
        "Praveen",
        "Employee First Name does not match"
    );

    // Step 9: Verify Last Name
    Assert.assertEquals(
        actualLastName,
        "Kumar",
        "Employee Last Name does not match"
    );

    System.out.println("Employee First Name: " + actualFirstName);

    System.out.println("Employee Last Name: " + actualLastName);

    System.out.println(
        "Employee personal information verified successfully"
    );
    System.out.println("========== Employee Details ==========");

}




@Test(enabled = false)
public void deleteEmployeeTest() {

    // Step 1: Login
    Login login = new Login(driver);
    login.loginToApplication("Admin", "admin123");

    // Step 2: Create PIM object
    Pim pim = new Pim(driver);

    // Step 3: Navigate to PIM
    pim.clickPimMenu();

    // Step 4: Open Employee List
    pim.clickEmployeeList();

    // Step 5: Search Test Employee
    pim.searchEmployee("Delete");

    // Step 6: Verify Employee Exists
    Assert.assertTrue(
        pim.isEmployeePresent("Delete", "Test"),
        "Test employee was not found"
    );

    System.out.println("Test employee found successfully");

    // Step 7: Click Delete Button
    pim.clickDeleteEmployee("Delete", "Test");

    // Step 8: Confirm Employee Deletion
    pim.confirmDeleteEmployee();

    // Step 9: Verify Success Message
    String actualMessage = pim.getSaveSuccessMessage();

    Assert.assertTrue(
        actualMessage.toLowerCase().contains("success"),
        "Employee deletion failed. Actual message: " + actualMessage
    );

    System.out.println("Deletion success message: " + actualMessage);

    // Step 10: Search Employee Again
    pim.searchEmployee("Delete");

    // Step 11: Verify Employee Record Removed
    Assert.assertTrue(
        pim.isEmployeeDeleted("Delete", "Test"),
        "Employee record was not deleted"
    );

    System.out.println(
        "Delete Employee test completed successfully"
    );
}



    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
