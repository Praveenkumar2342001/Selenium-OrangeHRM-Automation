
package in.page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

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

        // Wait for search results to load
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
            "//div[contains(@class,'oxd-table-card')]" +
            "[.//div[normalize-space()='" + first + "']]" +
            "[.//div[normalize-space()='" + last + "']]"
        );

        try {
            return wait.until(
                ExpectedConditions.visibilityOfElementLocated(employeeRow)
            ).isDisplayed();

        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }
}
