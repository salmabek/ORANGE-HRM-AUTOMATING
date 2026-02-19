package Pages;

import Utility.Utility;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class RecruitmentPage {


    private final WebDriver driver;

    /* Locators  */
    private final By addRecruitmentHeader = By.xpath("//h6[normalize-space()='Add Candidate']");
    private final By addButton = By.xpath("//button[normalize-space()='Add']");
    private final By saveButton = By.xpath("//button[normalize-space()='Save']");
    private final By firstNameCandidate = By.name("firstName");
    private final By middleNameCandidate = By.name("middleName");
    private final By lastNameCandidate = By.name("lastName");
    private final By loader = By.cssSelector(".oxd-form-loader");
    private final By emailCandidate = By.xpath("//label[text()='Email']/ancestor::div[contains(@class,'oxd-input-group')]//input");
    private final By contactNumberCandidate = By.xpath("//label[text()='Contact Number']/ancestor::div[contains(@class,'oxd-input-group')]//input");

    private final By fileUploadField = By.cssSelector("input[type='file']");

    // Constructor
    public RecruitmentPage(WebDriver driver) {
        this.driver = driver;

    }
    public void uploadCandidateSpecification(String filePath)
    {
        WebElement upload = driver.findElement(fileUploadField);
        /* Absolute path to file  */
        upload.sendKeys(filePath);
    }


    /* Fill in the firstName */
    public void fillFirstName(String firstName) {
        driver.findElement(firstNameCandidate).sendKeys(firstName);
    }

    /* Fill in the middleName */
    public void fillMiddleName(String middleName) {
        driver.findElement(middleNameCandidate).sendKeys(middleName);
    }

    /* Fill in the lastName */
    public void fillLastName(String lastName) {
        driver.findElement(lastNameCandidate).sendKeys(lastName);
    }

    /* Fill in Email */
    public void fillEmail(String email) {
        driver.findElement(emailCandidate).sendKeys(email);
    }

    /* Fill in Contact Number */
    public void fillContactNumber(String contactNumber) {
        driver.findElement(contactNumberCandidate).sendKeys(contactNumber);
    }

    /* Click on the Add Button */
    public void clickAddCandidate() {
        driver.findElement(addButton).click();
    }

    /* Click on the Save Button */
    public void saveCandidate() {
        driver.findElement(saveButton).click();
    }

    /* Add a User */
    public void addCandidate(String firstName, String middleName, String lastName, String email, String contactNumber, String filePath) throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        Utility utility = new Utility(driver);
        clickAddCandidate();
        /* Wait until the page of Add User is loaded */
        utility.waitForLoaderToDisappear(loader);
        wait.until(ExpectedConditions.visibilityOfElementLocated(addRecruitmentHeader));
        /* Check the header Add User */
        fillFirstName(firstName);
        fillMiddleName(middleName);
        fillLastName(lastName);
        utility.selectDropdownByIndex("Vacancy",7);
        fillEmail(email);
        fillContactNumber(contactNumber);
        uploadCandidateSpecification(filePath);
        // Click Save with JS
        WebElement save = wait.until(ExpectedConditions.elementToBeClickable(saveButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", save);


        Thread.sleep(100000);
        // Wait for loader
        utility.waitForLoaderToDisappear(loader);
        // Verify job title appears in the list
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".oxd-table")));

    }
}
