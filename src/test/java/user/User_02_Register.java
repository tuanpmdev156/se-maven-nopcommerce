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
import pageObjects.PageGenerator;
import pageObjects.RegisterPO;

public class User_02_Register extends BaseTest {

    private HomePO homePage;
    private RegisterPO registerPage;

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
    public void TC_01_Register_With_Empty_Data(){
        homePage.clickToRegisterMenu();
        registerPage = PageGenerator.getRegisterPage(driver);
        registerPage.clickToRegisterButton();
        verifyEquals(registerPage.getFirstNameErrorMsg(),"First name is required.");
        verifyEquals(registerPage.getLastNameErrorMsg(),"Last name is required.");
        verifyEquals(registerPage.getEmailErrorMsg(),"Email is required.");
        verifyEquals(registerPage.getRequiredPasswordErrorMsg(),"Password is required.");
    }

    @Test
    public void TC_02_Register_With_Invalid_Email(){
        registerPage.enterToEmailTextbox(User_Data.INVALID_EMAIL_ADDRESS);
        verifyEquals(registerPage.getEmailErrorMsg(),"Wrong email");
    }
//    Use for
//    @Test
//    public void TC_03_Register_With_Valid_Info(){
//        registerPage.enterToFirstNameTextbox(User_Data.FIRST_NAME);
//        registerPage.enterToLastNameTextbox(User_Data.LAST_NAME);
//        registerPage.enterToEmailTextbox(User_Data.EMAIL_ADDRESS);
//        registerPage.enterToPasswordTextbox(User_Data.PASSWORD);
//        registerPage.enterToConfirmPasswordTextbox(User_Data.PASSWORD);
//        registerPage.clickToRegisterButton();
//        verifyEquals(registerPage.getRegistrationSuccessMsg(),"Your registration completed");
//    }

    @Test
    public void TC_04_Register_With_Existing_Email(){
        registerPage.enterToFirstNameTextbox(User_Data.FIRST_NAME);
        registerPage.enterToLastNameTextbox(User_Data.LAST_NAME);
        registerPage.enterToEmailTextbox(User_Data.EMAIL_ADDRESS);
        registerPage.enterToPasswordTextbox(User_Data.PASSWORD);
        registerPage.enterToConfirmPasswordTextbox(User_Data.PASSWORD);
        registerPage.clickToRegisterButton();
        verifyEquals(registerPage.getValidationSummaryError(),"The specified email already exists");
    }
    @Test
    public void TC_05_Register_With_Password_Less_Than_6_Characters (){
        registerPage.enterToPasswordTextbox(User_Data.INVALID_PASSWORD);
        registerPage.clickToRegisterButton();
        verifyEquals(registerPage.getPasswordRuleErrorMsg(),"Password must meet the following rules: " +
                "must have at least 6 characters and not greater than 64 characters");
    }
    @Test
    public void TC_06_Password_And_CfPassword_Dont_Match (){
        registerPage.enterToPasswordTextbox(User_Data.PASSWORD);
        registerPage.enterToConfirmPasswordTextbox(User_Data.INVALID_PASSWORD);
        registerPage.clickToRegisterButton();
        verifyEquals(registerPage.getConfirmPasswordErrorMsg(),"The password and confirmation password do not match.");
    }

    @AfterClass
    public void afterClass(){
        closeBrowserDriver();
    }
}
