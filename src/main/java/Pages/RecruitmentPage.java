package Pages;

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
    private final By emailCandidate = By.xpath("//label[text()='Email']/ancestor::div[contains(@class,'oxd-input-group')]//input");
    private final By contactNumberCandidate = By.xpath("//label[text()='Contact Number']/ancestor::div[contains(@class,'oxd-input-group')]//input");
    private final By loader = By.cssSelector(".oxd-form-loader");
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

    private void waitForLoaderToDisappear() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));


        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(loader));
        } catch (TimeoutException e) {
            System.out.println("Loader not found or already disappeared.");
        }
    }

    private List<WebElement> getDropdownWebElements(String label) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click the dropdown field
        WebElement dropdown = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//label[text()='" + label + "']/ancestor::div[contains(@class,'oxd-input-group')]//div[contains(@class,'oxd-select-text-input')]")
                )
        );
        dropdown.click();

        // Wait for dropdown container
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.oxd-select-dropdown")));

        // Return all option elements
        return wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.cssSelector("div.oxd-select-dropdown .oxd-select-option")
                )
        );
    }
    public void selectDropdownByIndex(String label, int index) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        List<WebElement> optionElements = getDropdownWebElements(label);

        if (index >= 0 && index < optionElements.size()) {
            WebElement option = optionElements.get(index);

            // Try normal click, fallback to JS
            try {
                option.click();
            } catch (Exception e) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);
            }

            // Wait until dropdown closes
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.oxd-select-dropdown")));
        } else {
            throw new IllegalArgumentException("Invalid index: " + index);
        }
    }



    /* Add a User */
    public void addCandidate(String firstName, String middleName, String lastName, String email, String contactNumber, String filePath) throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        clickAddCandidate();
        /* Wait until the page of Add User is loaded */
        waitForLoaderToDisappear();
        wait.until(ExpectedConditions.visibilityOfElementLocated(addRecruitmentHeader));
        /* Check the header Add User */
        fillFirstName(firstName);
        fillMiddleName(middleName);
        fillLastName(lastName);
        selectDropdownByIndex("Vacancy", 3);
        fillEmail(email);
        fillContactNumber(contactNumber);
        uploadCandidateSpecification(filePath);
        // Locate the date input by its class
        WebElement dateInput = driver.findElement(By.cssSelector(".oxd-input--active"));

        // Set a specific date (must be yyyy-mm-dd format for type="date")
        dateInput.sendKeys("2026-02-10");

        // Click Save with JS
        WebElement save = wait.until(ExpectedConditions.elementToBeClickable(saveButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", save);

        // Wait for loader
        waitForLoaderToDisappear();

        // Verify job title appears in the list
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".oxd-table")));

    }










}
