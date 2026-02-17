package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class JobTitlePage {

    private final WebDriver driver;

    /* Locators */
    private final By addButton = By.xpath("//button[normalize-space()='Add']");
    private final By saveButton = By.xpath("//button[normalize-space()='Save']");
    private final By addJobTitleHeader = By.xpath("//h6[normalize-space()='Add Job Title']");
    private final By editJobTitleHeader = By.xpath("//h6[normalize-space()='Edit Job Title']");
    private final By jobTitleText = By.xpath("//label[text()='Job Title']/ancestor::div[contains(@class,'oxd-input-group')]//input");
    private final By jobTitleDescription = By.xpath("//label[text()='Job Description']/ancestor::div[contains(@class,'oxd-input-group')]//textarea");
    private final By notes = By.xpath("//label[normalize-space()='Note']/ancestor::div[contains(@class,'oxd-input-group')]//textarea");
    private final By fileUploadField = By.cssSelector("input[type='file']");
    private final By loader = By.cssSelector(".oxd-form-loader");
    private final By jobTitlesHeader = By.xpath("//h6[normalize-space()='Job Titles']");

    public JobTitlePage(WebDriver driver) {this.driver = driver;}

    private void waitForLoaderToDisappear() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(loader));
        } catch (TimeoutException e) {
            System.out.println("Loader not found or already disappeared.");
        }
    }
    public void addJobTitle(String jobTitle, String filePath) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Click Add
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
        wait.until( ExpectedConditions.visibilityOfElementLocated(addJobTitleHeader));

        // Fill form
        fillJobTitle(jobTitle);
        fillJobDescription();
        uploadJobSpecification(filePath); // re-enable if required
        fillNotes();

        // Click Save with JS
        WebElement save = wait.until(ExpectedConditions.elementToBeClickable(saveButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", save);

        // Wait for loader
        waitForLoaderToDisappear();

        // Verify job title appears in the list
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".oxd-table")));

    }


    public void fillJobTitle(String jobTitle) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

     /* Wait input Job Title visible */
     wait.until(ExpectedConditions.visibilityOfElementLocated(jobTitleText));

     /* Type job title */
     driver.findElement(jobTitleText).sendKeys(jobTitle);
    }

    public void fillJobDescription()
    {
        String standardText = "This role requires professionalism, collaboration, and a commitment to achieving organizational goals.";
        driver.findElement(jobTitleDescription).clear();
        driver.findElement(jobTitleDescription).sendKeys(standardText);
    }

    public void fillNotes()
    {
        String standardText = "Le Lorem Ipsum est simplement du faux texte employé dans la composition et la mise en page avant impression. Le Lorem Ipsum est le faux texte standard de l'imprimerie depuis les années 1500, quand un imprimeur anonyme assembla ensemble des morceaux de texte pour réaliser un livre spécimen de polices de texte.";
        driver.findElement(notes).clear();
        driver.findElement(notes).sendKeys(standardText);
    }

    public void uploadJobSpecification(String filePath)
    {
        WebElement upload = driver.findElement(fileUploadField);
        /* Absolute path to file  */
        upload.sendKeys(filePath);
    }

    /* Click on Edit User */
    public void clickEdit(String jobTitle)
    {

        By row = By.xpath(String.format("//div[@role='row'][.//div[normalize-space()='%s']]", jobTitle));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(row));
        By editButton = By.xpath(
                String.format(
                        "//div[@role='row'][.//div[normalize-space()='%s']]//button[.//i[contains(@class,'bi-pencil-fill')]]",
                        jobTitle
                )
        );
        wait.until(ExpectedConditions.elementToBeClickable(editButton)).click();
        waitForLoaderToDisappear();
    }

    public String editJobTitle(String addedJobTitle, String JobTitleToFill, String filePath ) throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        clickEdit(addedJobTitle);

        /* Check the header Edit User */
        wait.until(ExpectedConditions.visibilityOfElementLocated(editJobTitleHeader));

        waitForLoaderToDisappear();
        WebElement jobTitleTitle = driver.findElement(jobTitleText);
        jobTitleTitle.sendKeys(Keys.CONTROL + "a");
        jobTitleTitle.sendKeys(Keys.DELETE);

        jobTitleTitle.sendKeys(JobTitleToFill);

        // Use JavaScript Executor to click the "Replace Current" radio button
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.querySelector(\"input[type='radio'][value='replaceCurrent']\").click();");

        // Optional: verify it is selected
        WebElement replaceRadio = driver.findElement(By.cssSelector("input[type='radio'][value='replaceCurrent']"));
        if (replaceRadio.isSelected()) {
            uploadJobSpecification(filePath);
        }
        /* Wait again before clicking save */
        WebElement save = wait.until(ExpectedConditions.elementToBeClickable(saveButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", save);

        // Wait for loader
        waitForLoaderToDisappear();

        // Verify job title appears in the list
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".oxd-table")));
        return JobTitleToFill;

    }
    /* Click on the Save Button */
    public void saveJobTitle() {driver.findElement(saveButton).click();}

    /* Click on delete a User */
    public void deleteJobTitle(String JobTitleText) throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(jobTitlesHeader));
        /* Get the delete Button corresponding to the user created */
        WebElement deleteButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='oxd-table-card'][.//div[normalize-space(text())='" + JobTitleText + "']]//i[contains(@class,'bi-trash')]")
        ));
        deleteButton.click();
        /* Wait for the modal container */
        WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("div.oxd-dialog-container-default")
        ));

        /* Click the "Yes, Delete" button inside the modal */
        WebElement confirmDelete = modal.findElement(By.xpath(".//button[normalize-space()='Yes, Delete']"));
        Thread.sleep(200);
        confirmDelete.click();
    }

}
