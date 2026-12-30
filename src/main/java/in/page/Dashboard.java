
package in.page;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Dashboard {

    WebDriver driver;
    WebDriverWait wait;

    // Dashboard heading
    By dashboardHeading =
        By.xpath("//h6[text()='Dashboard']");

    // Dashboard widgets - only direct child widgets
    By dashboardWidgets =
        By.xpath("//div[contains(@class,'orangehrm-dashboard-grid')]/div[contains(@class,'orangehrm-dashboard-widget')]");

    // Actual widget titles
    By widgetTitles =
        By.xpath("//div[contains(@class,'orangehrm-dashboard-grid')]/div[contains(@class,'orangehrm-dashboard-widget')]//div[contains(@class,'orangehrm-dashboard-widget-header')]//p");

    // PIM navigation
    By pimMenu =
        By.xpath("//span[normalize-space()='PIM']/ancestor::a");

    // PIM page heading
    By pimHeading =
        By.xpath("//h6[text()='PIM']");

    public Dashboard(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
            driver, Duration.ofSeconds(20)
        );

        PageFactory.initElements(driver, this);
    }

    // Wait for Dashboard to load
    public void waitForDashboard() {

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                dashboardHeading
            )
        );
    }

    // Verify Dashboard heading
    public boolean isDashboardDisplayed() {

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                dashboardHeading
            )
        ).isDisplayed();
    }

    // Get Dashboard widgets
    public List<WebElement> getDashboardWidgets() {

        wait.until(
            ExpectedConditions.presenceOfAllElementsLocatedBy(
                dashboardWidgets
            )
        );

        return driver.findElements(dashboardWidgets);
    }

    // Get widget titles
    public List<WebElement> getWidgetTitles() {

        return wait.until(
            ExpectedConditions.visibilityOfAllElementsLocatedBy(
                widgetTitles
            )
        );
    }

    // Verify widgets are displayed
    public boolean areWidgetsDisplayed() {

        List<WebElement> widgets = getDashboardWidgets();

        for (WebElement widget : widgets) {

            if (!widget.isDisplayed()) {
                return false;
            }
        }

        return !widgets.isEmpty();
    }

    // Navigate to PIM
    public void clickPimMenu() {

        wait.until(
            ExpectedConditions.elementToBeClickable(pimMenu)
        ).click();
    }

    // Verify PIM page
    public boolean isPimPageDisplayed() {

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                pimHeading
            )
        ).isDisplayed();
    }
}
