package user;

import common.BaseTest;
import common.data.User_Data;
import common.helper.StepLogger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pageObjects.HomePO;
import pageObjects.LoginPO;
import pageObjects.PageGenerator;

public class User_01_Login extends BaseTest {

    private HomePO homePage;
    private LoginPO loginPage;
    private WebDriver driver;

    @Parameters({"browser", "url"})
    @BeforeClass
    public void beforeClass(String browserName, String url){
        StepLogger.reset(); // reset to step 1
        StepLogger.logStep("BeforeClass", "Open URL");
        driver = getBrowserDriver(browserName,url);
        homePage = PageGenerator.getHomePage(driver);
    }
    @Test
    public void TC_01_Login_With_Empty_Data(){
        homePage.clickToLoginMenu();
        loginPage = PageGenerator.getLoginPage(driver);
        loginPage.clickToLoginButton();
        verifyEquals(loginPage.getEmailErrorMsg(),"Please enter your email");
    }
    @Test
    public void TC_02_Login_With_Invalid_Email(){
        homePage.clickToLoginMenu();
        loginPage = PageGenerator.getLoginPage(driver);
        loginPage.enterToEmailTextbox(User_Data.INVALID_EMAIL_ADDRESS);
        loginPage.clickToLoginButton();
        verifyEquals(loginPage.getEmailErrorMsg(),"Wrong email");
    }
    @Test
    public void TC_03_Login_With_Unregistered_Email(){
        homePage.clickToLoginMenu();
        loginPage = PageGenerator.getLoginPage(driver);
        loginPage.enterToEmailTextbox(User_Data.UNREGISTERED_EMAIL_ADDRESS);
        loginPage.enterToPasswordTextbox(User_Data.PASSWORD);
        loginPage.clickToLoginButton();
        verifyEquals(loginPage.getValidationErrorMsg(),"Login was unsuccessful. Please correct the errors and try again.");
        verifyEquals(loginPage.getSubValidationErrorMsg(),"No customer account found");

    }
    @Test
    public void TC_04_Login_With_No_Password(){
        homePage.clickToLoginMenu();
        loginPage = PageGenerator.getLoginPage(driver);
        loginPage.enterToEmailTextbox(User_Data.EMAIL_ADDRESS);
        loginPage.clickToLoginButton();
        verifyEquals(loginPage.getValidationErrorMsg(),"Login was unsuccessful. Please correct the errors and try again.");
        verifyEquals(loginPage.getSubValidationErrorMsg(),"The credentials provided are incorrect");

    }
    @Test
    public void TC_05_Login_With_Wrong_Password(){
        homePage.clickToLoginMenu();
        loginPage = PageGenerator.getLoginPage(driver);
        loginPage.enterToEmailTextbox(User_Data.EMAIL_ADDRESS);
        loginPage.enterToPasswordTextbox(User_Data.WRONG_PASSWORD);
        loginPage.clickToLoginButton();
        verifyEquals(loginPage.getValidationErrorMsg(),"Login was unsuccessful. Please correct the errors and try again.");
        verifyEquals(loginPage.getSubValidationErrorMsg(),"The credentials provided are incorrect");

    }
    @Test
    public void TC_06_Login_With_Valid_Email_Password(){
        homePage.clickToLoginMenu();
        loginPage = PageGenerator.getLoginPage(driver);
        loginPage.enterToEmailTextbox(User_Data.EMAIL_ADDRESS);
        loginPage.enterToPasswordTextbox(User_Data.PASSWORD);
        loginPage.clickToLoginButton();
        homePage = PageGenerator.getHomePage(driver);
        verifyTrue(homePage.isMyAccountDisplayed());
    }

    @AfterClass
    public void afterClass(){
        closeBrowserDriver();
    }

}
