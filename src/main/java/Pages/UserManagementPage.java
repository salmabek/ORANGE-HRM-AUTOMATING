package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserManagementPage {
    private final WebDriver driver;

    /* Locators  */
    private final By addButton = By.xpath("//button[normalize-space()='Add']");
    private final By saveButton = By.xpath("//button[normalize-space()='Save']");
    private final By searchButton = By.xpath("//button[normalize-space()='Search']");
    private final By addUserHeader = By.xpath("//h6[normalize-space()='Add User']");
    private final By editUserHeader = By.xpath("//h6[normalize-space()='Edit User']");
    private final By userNameField = By.xpath("//label[text()='Username']/ancestor::div[contains(@class,'oxd-input-group')]//input");
    private final By passwordField = By.xpath("//label[text()='Password']/ancestor::div[contains(@class,'oxd-input-group')]//input[@type='password']");
    private final By confirmPasswordField = By.xpath("//label[text()='Confirm Password']/ancestor::div[contains(@class,'oxd-input-group')]//input[@type='password']");
    private final By usernameSearchField = By.xpath("//label[text()='Username']/../following-sibling::div//input");
    private final By employeeInputLocator = By.xpath(
            "//label[text()='Employee Name']/ancestor::div[contains(@class,'oxd-input-group')]//input"
    );
    private final By loader = By.cssSelector(".oxd-form-loader");
    private final By checkboxPassword =By.xpath("//input[@type='checkbox' and @value='true']");
    private final By adminHeader = By.xpath("//h5[text()='System Users']");

    // Constructor
    public UserManagementPage(WebDriver driver) {
        this.driver = driver;
    }


    /* Select a value from the DropDownList */
    public void selectDropdownByLabel(String label, String value) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement dropdown = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//label[text()='" + label + "']/ancestor::div[contains(@class,'oxd-input-group')]//div[contains(@class,'oxd-select-text-input')]")
                )
        );
        dropdown.click();


        WebElement option = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@role='option']//span[text()='" + value + "']")
                )
        );
        option.click();
    }




    public void selectEmployeeFromAutocompleteInEdit(By employeeInputLocator, String searchLetter) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Step 1: Wait for the input inside the autocomplete wrapper
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(employeeInputLocator));
        input.clear();
        input.sendKeys(searchLetter);

        // Step 2: Wait for dropdown suggestions (they may only show first letters)
        By listBoxOptions = By.xpath("//div[@role='listbox']//span");
        List<WebElement> options = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(listBoxOptions));

        if (options.isEmpty()) {
            throw new NoSuchElementException("No autocomplete suggestions appeared for letter: " + searchLetter);
        }

        // Step 3: Always click the first suggestion (since Edit only shows initials/letters)
        WebElement toClick = options.get(0);
        wait.until(ExpectedConditions.elementToBeClickable(toClick)).click();

        // Step 4: Wait until dropdown disappears
        wait.until(ExpectedConditions.invisibilityOf(toClick));

        // Step 5: Verify that the hidden binding is set (important for Edit form validation)
        String filledValue = input.getAttribute("value");
        System.out.println("Employee field value after selection: " + filledValue);
    }




    /* Fill in the UserName Form */
    public void fillUsername(String username) {driver.findElement(userNameField).sendKeys(username);}
    /* Fill in the Password Form */
    public void fillPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }
    /* Fill in the password Form */
    public void confirmPassword(String password) {
        driver.findElement(confirmPasswordField).sendKeys(password);
    }
    /* Click on the Add Button */
    public void clickAddUser() {
        driver.findElement(addButton).click();
    }
    /* Click on the Save Button */
    public void saveUser() {driver.findElement(saveButton).click();}

    /* Add a User */
    public void addUser(String username, String password) throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        clickAddUser();
        /* Wait until the page of Add User is loaded */
        waitForLoaderToDisappear();
        wait.until(ExpectedConditions.visibilityOfElementLocated(addUserHeader));
        /* Check the header Add User */
        selectDropdownByLabel("User Role", "Admin");
        selectDropdownByLabel("Status", "Enabled");
        selectEmployeeFromAutocompleteInEdit(employeeInputLocator, "A");
        System.out.println(driver.findElement(employeeInputLocator).getText());
        fillUsername(username);
        fillPassword(password);
        confirmPassword(password);
        saveUser();
    }

    /* Search a User */
    public void searchUser(String username) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(usernameSearchField));
        searchInput.clear();
        searchInput.sendKeys(username);
    }

    private void waitForLoaderToDisappear() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));



        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(loader));
        } catch (TimeoutException e) {
            System.out.println("Loader not found or already disappeared.");
        }
    }

    /* Click on Edit User */
    public void clickEdit(String username)
    {

        By row = By.xpath(String.format("//div[@role='row'][.//div[normalize-space()='%s']]", username));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(row));
        By editButton = By.xpath(
                String.format(
                        "//div[@role='row'][.//div[normalize-space()='%s']]//button[.//i[contains(@class,'bi-pencil-fill')]]",
                        username
                )
        );
        wait.until(ExpectedConditions.elementToBeClickable(editButton)).click();
        waitForLoaderToDisappear();
    }

    public String editUser(String addedUserName, String usernameToFill, String password) throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        clickEdit(addedUserName);
        /* Check the header Edit User */
        wait.until(ExpectedConditions.visibilityOfElementLocated(editUserHeader));
        /* Change dropdowns User Role and Status*/
        selectDropdownByLabel("User Role", "ESS");
        selectDropdownByLabel("Status", "Disabled");
        waitForLoaderToDisappear();
        /* Fill a new Username */
        WebElement userNameElement = driver.findElement(userNameField);
        userNameElement.sendKeys(Keys.CONTROL + "a");
        userNameElement.sendKeys(Keys.DELETE);
        userNameElement.sendKeys(usernameToFill);
        waitForLoaderToDisappear();
        /* Fill employee Name */
        WebElement inputEmployee = driver.findElement(employeeInputLocator);
        inputEmployee.sendKeys(Keys.CONTROL + "a");
        inputEmployee.sendKeys(Keys.DELETE);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Type for hints...']")));
        By employeeInputLocator = By.cssSelector("div.oxd-autocomplete-wrapper input[placeholder='Type for hints...']");
        selectEmployeeFromAutocompleteInEdit(employeeInputLocator, "A");
        System.out.println(driver.findElement(employeeInputLocator).getText());


        waitForLoaderToDisappear();

        /* Check Yes to Fill a new Password */
        WebElement checkbox = driver.findElement(checkboxPassword);
        Actions actions = new Actions(driver);
        actions.moveToElement(checkbox).click().perform();

        /* Fill in the password and confirm password Fields */
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
        fillPassword(password);
        confirmPassword(password);

        /* Wait again before clicking save */
        waitForLoaderToDisappear();
        WebElement save = wait.until(ExpectedConditions.elementToBeClickable(saveButton));
        save.click();
        waitForLoaderToDisappear();


        return usernameToFill;
    }

    /* Click on delete a User */
    public void deleteUser(String username) throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until( ExpectedConditions.visibilityOfElementLocated(adminHeader));
        /* Get the delete Button corresponding to the user created */
        WebElement deleteButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='oxd-table-card'][.//div[normalize-space(text())='" + username + "']]//i[contains(@class,'bi-trash')]")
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













