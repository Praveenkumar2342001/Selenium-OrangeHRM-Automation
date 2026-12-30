
package in.page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;
public class Pim {

    WebDriver driver;
    WebDriverWait wait;

    public Pim(WebDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        PageFactory.initElements(driver, this);
    }

    // PIM menu
    public void clickPimMenu() {

        By pimMenu = By.xpath("//a[.//span[normalize-space()='PIM']]");

        WebElement pim = wait.until(
            ExpectedConditions.elementToBeClickable(pimMenu)
        );

        pim.click();

        System.out.println("PIM menu clicked successfully");
    }

    // Add Employee button
    @FindBy(xpath = "//button[.//i[contains(@class,'bi-plus')]]")
    private WebElement addButton;

    // Employee details
    @FindBy(name = "firstName")
    private WebElement firstName;

    @FindBy(name = "lastName")
    private WebElement lastName;

    // Save button
    @FindBy(xpath = "//button[@type='submit']")
    private WebElement saveButton;

    // Other ID
    @FindBy(xpath = "(//input[contains(@class,'oxd-input')])[2]")
    private WebElement otherId;

    // Employee List
    @FindBy(xpath = "//a[normalize-space()='Employee List']")
    private WebElement employeeList;

    // Employee Search
    @FindBy(xpath = "(//input[@placeholder='Type for hints...'])[1]")
    private WebElement employeeName;

    @FindBy(xpath = "//button[normalize-space()='Search']")
    private WebElement searchButton;

    // Configuration
    @FindBy(xpath = "//span[normalize-space()='Configuration']")
    private WebElement configurationButton;

    @FindBy(xpath = "//a[normalize-space()='Optional Fields']")
    private WebElement optionalField;
    @FindBy(className = "oxd-toast-content-text")
    private WebElement successMessage;

    public String getSaveSuccessMessage() {

        WebElement message = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.className("oxd-toast-content-text")
            )
        );

        String actualMessage = message.getText();

        System.out.println("Actual success message: " + actualMessage);

        return actualMessage;
    }

    // Page Actions

    public void clickAddButton() {

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
            By.className("oxd-form-loader")
        ));

        wait.until(ExpectedConditions.elementToBeClickable(addButton));

        addButton.click();

        wait.until(ExpectedConditions.visibilityOf(firstName));

        System.out.println("Add Employee page opened successfully");
    }

    public void enterFirstName(String name) {
        wait.until(ExpectedConditions.visibilityOf(firstName));
        firstName.sendKeys(name);
    }

    public void enterLastName(String name) {
        wait.until(ExpectedConditions.visibilityOf(lastName));
        lastName.sendKeys(name);
    }

    
    public void enterOtherId(String id) {
        wait.until(ExpectedConditions.visibilityOf(otherId));
        otherId.sendKeys(id);
    }




public void clickSaveButton() {

    By personalDetailsSave = By.xpath(
        "//form[.//input[@name='firstName']]" +
        "//button[@type='submit' and normalize-space()='Save']"
    );

    WebElement save = wait.until(
        ExpectedConditions.elementToBeClickable(personalDetailsSave)
    );

    org.openqa.selenium.interactions.Actions actions =
        new org.openqa.selenium.interactions.Actions(driver);

    actions.moveToElement(save).click().perform();

    System.out.println("Personal Details Save button clicked");
}

    public void clickEmployeeList() {
        wait.until(ExpectedConditions.elementToBeClickable(employeeList));
        employeeList.click();
    }



public void searchEmployee(String name) {

    // Wait for Employee Name field
    wait.until(ExpectedConditions.visibilityOf(employeeName));

    // Enter employee name
    employeeName.clear();
    employeeName.sendKeys(name);

    // Click Search button
    wait.until(ExpectedConditions.elementToBeClickable(searchButton));
    searchButton.click();

    // Wait for search loading to finish
    wait.until(ExpectedConditions.invisibilityOfElementLocated(
        By.className("oxd-form-loader")
    ));

    System.out.println("Employee search completed");
}

public void clickEditEmployee(String first, String last) {

    // Locate employee row
    By employeeRow = By.xpath(
        "//div[contains(@class,'oxd-table-card')]" +
        "[.//div[normalize-space()='" + first + "']]" +
        "[.//div[normalize-space()='" + last + "']]"
    );

    // Wait until employee row is visible
    WebElement row = wait.until(
        ExpectedConditions.visibilityOfElementLocated(employeeRow)
    );

    // Locate Edit button inside employee row
    WebElement editButton = row.findElement(
        By.xpath(".//button[.//i[contains(@class,'bi-pencil-fill')]]")
    );

    // Scroll to Edit button
    org.openqa.selenium.JavascriptExecutor js =
        (org.openqa.selenium.JavascriptExecutor) driver;

    js.executeScript(
        "arguments[0].scrollIntoView({block: 'center'});",
        editButton
    );

    // Wait until Edit button is clickable
    wait.until(ExpectedConditions.elementToBeClickable(editButton));

    // Click Edit button
    js.executeScript("arguments[0].click();", editButton);

    // Wait until loading overlay disappears
    wait.until(ExpectedConditions.invisibilityOfElementLocated(
        By.className("oxd-form-loader")
    ));

    // Wait for Last Name field on Edit Employee page
    wait.until(ExpectedConditions.visibilityOfElementLocated(
        By.name("lastName")
    ));

    System.out.println("Edit Employee page opened successfully");
    
}


public void updateLastName(String updatedName) {

    By loader = By.className("oxd-form-loader");
    By lastNameField = By.name("lastName");

    // Wait for page loading to finish
    wait.until(ExpectedConditions.invisibilityOfElementLocated(loader));

    // Locate Last Name field
    WebElement lastNameInput = wait.until(
        ExpectedConditions.elementToBeClickable(lastNameField)
    );

    // Select existing text and replace it
    lastNameInput.click();
    lastNameInput.sendKeys(
        org.openqa.selenium.Keys.chord(
            org.openqa.selenium.Keys.COMMAND, "a"
        )
    );
    lastNameInput.sendKeys(org.openqa.selenium.Keys.BACK_SPACE);
    lastNameInput.sendKeys(updatedName);

    // Verify updated value
    String actualValue = lastNameInput.getAttribute("value");

    System.out.println("Expected Last Name: " + updatedName);
    System.out.println("Actual Last Name: " + actualValue);

    if (!updatedName.equals(actualValue)) {
        throw new RuntimeException(
            "Last Name was not updated correctly"
        );
    }

    System.out.println("Last Name updated successfully");
}

public boolean isEmployeePresent(String first, String last) {

    By employeeRow = By.xpath(
        "//div[contains(@class,'oxd-table-card')" +
        " and contains(.,'" + first + "')" +
        " and contains(.,'" + last + "')]"
    );

    try {
        WebElement row = wait.until(
            ExpectedConditions.visibilityOfElementLocated(employeeRow)
        );

        System.out.println("Employee found: " + row.getText());
        return true;

    } catch (TimeoutException e) {
        System.out.println("Employee not found.");
        return false;
    }
}


    // Get Employee First Name

public String getEmployeeFirstName() {

    By firstNameField = By.name("firstName");

    WebElement firstNameInput = wait.until(
        ExpectedConditions.visibilityOfElementLocated(firstNameField)
    );

    // Wait until First Name contains a value
    wait.until(driver ->
        !driver.findElement(firstNameField)
               .getAttribute("value").trim().isEmpty()
    );

    String actualValue = firstNameInput.getAttribute("value");

    System.out.println("First Name Retrieved: " + actualValue);

    return actualValue;
}

    // Get Employee Last Name

public String getEmployeeLastName() {

    By lastNameField = By.name("lastName");

    WebElement lastNameInput = wait.until(
        ExpectedConditions.visibilityOfElementLocated(lastNameField)
    );

    // Wait until Last Name contains a value
    wait.until(driver ->
        !driver.findElement(lastNameField)
               .getAttribute("value").trim().isEmpty()
    );

    String actualValue = lastNameInput.getAttribute("value");

    System.out.println("Last Name Retrieved: " + actualValue);

    return actualValue;
}




public void clickDeleteEmployee(String first, String last) {

    By employeeRow = By.xpath(
        "//div[contains(@class,'oxd-table-card')" +
        " and contains(.,'" + first + "')" +
        " and contains(.,'" + last + "')]"
    );

    WebElement row = wait.until(
        ExpectedConditions.visibilityOfElementLocated(employeeRow)
    );

    System.out.println("Employee row located successfully");

    // Locate Delete button inside employee row
    WebElement deleteButton = row.findElement(
        By.xpath(".//button[.//i[contains(@class,'bi-trash')]]")
    );

    // Scroll down to the Delete button
    JavascriptExecutor js = (JavascriptExecutor) driver;

    js.executeScript(
        "arguments[0].scrollIntoView({block: 'center'});",
        deleteButton
    );

    // Wait until Delete button is clickable
    wait.until(ExpectedConditions.elementToBeClickable(deleteButton));

    // Click Delete button
    deleteButton.click();

    System.out.println("Delete button clicked successfully");

    // Wait for confirmation popup
    wait.until(ExpectedConditions.visibilityOfElementLocated(
        By.xpath("//button[normalize-space()='Yes, Delete']")
    ));

    System.out.println("Delete confirmation popup displayed");
}




public void confirmDeleteEmployee() {

    By confirmDelete = By.xpath(
        "//button[normalize-space()='Yes, Delete']"
    );

    WebElement confirmButton = wait.until(
        ExpectedConditions.elementToBeClickable(confirmDelete)
    );

    confirmButton.click();

    System.out.println("Employee deletion confirmed");
}



public boolean isEmployeeDeleted(String first, String last) {

    By employeeRow = By.xpath(
        "//div[contains(@class,'oxd-table-card')]" +
        "[.//div[normalize-space()='" + first + "']]" +
        "[.//div[normalize-space()='" + last + "']]"
    );

    try {

        // Wait until the employee row disappears
        wait.until(
            ExpectedConditions.invisibilityOfElementLocated(employeeRow)
        );

        System.out.println("Employee record deleted successfully");

        return true;

    } catch (TimeoutException e) {

        System.out.println("Employee record still exists");

        return false;
    }
}




}

