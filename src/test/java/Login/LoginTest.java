package Login;

import AddUser.NameGenerator;
import AddUser.PasswordGenerator;
import AddUser.UserGenerator;
import Base.BasesTest;
import JobTitle.JobTitleGenerator;
import Pages.*;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.List;


public class LoginTest extends BasesTest {
    protected HomePage homePage;

    private final By adminXpath = By.xpath("//h6[text()='Admin']");
    private final By SystemUserHeader = By.xpath("//h5[text()='System Users']");
    private final By jobTitleHeader = By.xpath("//h6[text()='Job Titles']");
    private final By adminHeader = By.xpath("//h6[text()='Dashboard']");
    private final By applicationStage = By.xpath("//h6[text()='Application Stage']");

    @Test
    public void testLogin() throws InterruptedException {

        /* Create an object Login and Login into the Platform */
        LoginPage loginPage = new LoginPage(driver);
        loginPage.setUserName("Admin",driver);
        loginPage.setPassword("admin123");
        homePage= loginPage.clickLoginButton();

        /* Wait until the <h6> element with text "Dashboard" is visible into the page Dashboard */
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        String homePageText = wait.until( ExpectedConditions.visibilityOfElementLocated(By.tagName("h6"))).getText();
        Assert.assertEquals(homePageText, "Dashboard");

        /* Redirect to The Administration Page */
       UserManagementPage userManagementObject = homePage.goToAdminPage();

        /* Store the UserNameField for adding a user */
      String addedUserName = UserGenerator.generateUsername();


        /* Add a User */
        userManagementObject.addUser(addedUserName, PasswordGenerator.generatePassword(20));

        /* Wait until back to Admin page SYSTEM USER */
       String SystemUserH= wait.until( ExpectedConditions.visibilityOfElementLocated(SystemUserHeader)).getText();
       Assert.assertEquals(SystemUserH, "System Users");

        /* Search a User */
        userManagementObject.searchUser(addedUserName);

        /* Edit a User */
        String updatedUsername = userManagementObject.editUser(addedUserName, UserGenerator.generateUsername(), PasswordGenerator.generatePassword(20) );
        System.out.println(updatedUsername);

        /* Wait until back to Admin page SYSTEM USER */
        String SystemUserHead = wait.until( ExpectedConditions.visibilityOfElementLocated(SystemUserHeader)).getText();
        Assert.assertEquals(SystemUserHead, "System Users");

        /* Delete a User */
        userManagementObject.deleteUser(updatedUsername);

        /* Go to Job Title Page */
        JobTitlePage jobTitleObject = homePage.goToJobTitlePage();

        /* Add a Job Title */
        String jobTitleAdded = JobTitleGenerator.generateJobTitle();
        jobTitleObject.addJobTitle(jobTitleAdded,"C:\\Users\\83k10\\Desktop\\CV.pdf");

        /* Wait until back to Main Job Titles */
        String jobTitleH = wait.until( ExpectedConditions.visibilityOfElementLocated(jobTitleHeader)).getText();
        Assert.assertEquals(jobTitleH, "Job Titles");

        /* Edit a Job Title */
        String updatedJobTitle =jobTitleObject.editJobTitle(jobTitleAdded,JobTitleGenerator.generateJobTitle(),"C:\\Users\\83k10\\Desktop\\CV_OLD.pdf");
        /* Delete a job Title */
        jobTitleObject.deleteJobTitle(updatedJobTitle);

        /* Go to Recruitment Module */
         RecruitmentPage recruitmentObject = homePage.goToRecruitmentPage();
         recruitmentObject.addCandidate(NameGenerator.uniqueNameUUID("Salma"), NameGenerator.uniqueNameUUID("Bekkali"), NameGenerator.uniqueNameUUID("Bekkali"),NameGenerator.uniqueEmailUUID("salmabekkali","gmail.com"),"0650044448","C:\\Users\\83k10\\Desktop\\CV_OLD.pdf");

        /* Wait until back to Main Job Titles */
        String applicationSg = wait.until( ExpectedConditions.visibilityOfElementLocated(applicationStage)).getText();
        Assert.assertEquals(applicationSg, "Application Stage");


    }
}
