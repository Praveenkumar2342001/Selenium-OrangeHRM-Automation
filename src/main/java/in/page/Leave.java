
package in.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Leave {

   

    public Leave(WebDriver driver) {
       
        PageFactory.initElements(driver, this);
    }

    // Leave menu
    @FindBy(xpath = "//span[normalize-space()='Leave']")
    private WebElement leaveMenu;

    // Apply tab
    @FindBy(xpath = "//a[normalize-space()='Apply']")
    private WebElement applyTab;

    // Leave type dropdown
    @FindBy(xpath = "//div[contains(@class,'oxd-select-text')]")
    private WebElement leaveType;

    // Start date
    @FindBy(xpath = "(//input[@placeholder='yyyy-dd-mm'])[1]")
    private WebElement startDate;

    // End date
    @FindBy(xpath = "(//input[@placeholder='yyyy-dd-mm'])[2]")
    private WebElement endDate;

    // Partial day option
    @FindBy(xpath = "//div[contains(@class,'oxd-switch-wrapper')]")
    private WebElement partialDay;

    // Page Actions

    public void clickLeaveMenu() {
        leaveMenu.click();
    }

    public void clickApplyTab() {
        applyTab.click();
    }

    public void selectLeaveType() {
        leaveType.click();
    }

    public void enterStartDate(String date) {
        startDate.clear();
        startDate.sendKeys(date);
    }

    public void enterEndDate(String date) {
        endDate.clear();
        endDate.sendKeys(date);
    }

    public void selectPartialDay() {
        partialDay.click();
    }
}
