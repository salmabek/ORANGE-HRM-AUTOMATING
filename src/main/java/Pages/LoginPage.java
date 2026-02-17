package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private final WebDriver driver;
    private final By UserName = By.name("username");
    private final By Password = By.name("password");
    private final By ButtonLogin = By.tagName("button");

    public LoginPage(WebDriver driver)
    {
        this.driver = driver;
    }

    /* Fill in the userName in the login Page */
    public void setUserName(String userName, WebDriver driver)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement userNameElement = wait.until(ExpectedConditions.presenceOfElementLocated(UserName));
        userNameElement.sendKeys(userName);
    }

    /* Fill in the password in the login Page */
    public void setPassword(String password)
    {
        driver.findElement(Password).sendKeys(password);
    }

    /* Click on the Login Button and redirect in Home Page */
    public HomePage clickLoginButton()
    {
        driver.findElement(ButtonLogin).click();
        return new HomePage(driver);
    }
}
