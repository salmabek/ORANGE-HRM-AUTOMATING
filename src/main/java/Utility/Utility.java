package Utility;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Utility {


    private WebDriver driver;


    public Utility(WebDriver driver) {
        this.driver = driver;
    }

    public void waitForLoaderToDisappear(By loader) {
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

    public void safeSelectDropdownByFirstLetter(By dropdownOptionsLocator, char firstLetter, By loader) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        waitForLoaderToDisappear(loader);

        List<WebElement> options = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(dropdownOptionsLocator)
        );

        for (WebElement option : options) {
            String text = option.getText().trim();
            if (!text.isEmpty() && Character.toLowerCase(text.charAt(0)) == Character.toLowerCase(firstLetter)) {
                option.click();
                return; // stop after first match
            }
        }

        // Debugging output if not found
        System.out.println("No option found starting with letter '" + firstLetter + "'");
        for (WebElement option : options) {
            System.out.println("Available option: " + option.getText());
        }
        throw new IllegalArgumentException("No option found starting with letter '" + firstLetter + "'");
    }

    public void selectEmployeeFromAutocomplete(By employeeInputLocator, String searchLetter) throws InterruptedException {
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

    public void selectEmployeeByFirstLetter(By employeeInputLocator, String firstLetter) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Step 1: Click input and type the first letter
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(employeeInputLocator));
        input.clear();
        input.sendKeys(firstLetter);

        // Step 2: Wait for autocomplete options to appear
        By optionsLocator = By.xpath("//div[@role='option']//span");
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(optionsLocator));

        // Step 3: Pick the first option safely
        WebElement firstOption = wait.until(ExpectedConditions.elementToBeClickable(optionsLocator));
        firstOption.click();

        // Step 4: Optional: wait until input field updates with the full value
        wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(employeeInputLocator, firstLetter)));

        System.out.println("Employee selected: " + input.getAttribute("value"));
    }




}