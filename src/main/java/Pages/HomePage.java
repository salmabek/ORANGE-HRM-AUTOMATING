package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private final WebDriver driver;
    private final By adminMenu = By.xpath("//span[text()='Admin']");
    private final By adminHeaderXpath = By.xpath("//h6[text()='Admin']");
    private final By adminJobHeaderXpath = By.xpath("//h6[normalize-space()='Job Titles']");
    private final By jobXPath = By.xpath("//span[normalize-space()='Job']");
    private final By jobTitleXpath = By.xpath("//a[normalize-space()='Job Titles']");

    public HomePage(WebDriver driver)
    {
        this.driver = driver;
    }

    public UserManagementPage goToAdminPage() {

        /* Click on Admin Menu */
        driver.findElement(adminMenu).click();
        /* Wait until The header of Administration is visible */
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(adminHeaderXpath));
        return new UserManagementPage(driver);
    }

    public JobTitlePage goToJobTitlePage() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        /* Click Job menu */
        wait.until(ExpectedConditions.elementToBeClickable(jobXPath)).click();
        /* Click Job Titles */
        wait.until(ExpectedConditions.elementToBeClickable(jobTitleXpath)).click();
        /* Wait until The header is visible */
        wait.until(ExpectedConditions.visibilityOfElementLocated(adminJobHeaderXpath));
        return new JobTitlePage(driver);
    }


}
