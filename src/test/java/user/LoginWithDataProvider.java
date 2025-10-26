package user;

import common.BaseTest;
import common.helper.ExcelHandler;
import common.helper.StepLogger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import pageObjects.HomePO;
import pageObjects.LoginPO;
import pageObjects.PageGenerator;

import java.io.IOException;

public class LoginWithDataProvider extends BaseTest {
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

    @DataProvider(name = "ExcelLoginData")
    public Object[][] loginWithExcelData() throws IOException {
        ExcelHandler excelHandler = new ExcelHandler();
        return excelHandler.getExcelData();
    }
    @DataProvider(name = "FixedlLoginData")
    public Object[][] loginWithFixedData() {
        return new Object[][] {
                {"", "", "Please enter your email"},
                {"invalidemail", "123456", "Wrong email"},
                {"unregistered@mail.com", "123456", "No customer account found"},
                {"valid@mail.com", "", "The credentials provided are incorrect"},
                {"valid@mail.com", "wrongpass", "The credentials provided are incorrect"},
                {"valid@mail.com", "correctpass", "Login was unsuccessful. Please correct the errors and try again."},
                {"janna.huel@gmail.com", "9st337740z9m5", ""}
        };
    }

    //@Test(dataProvider = "FixedlLoginData")
    @Test(dataProvider = "ExcelLoginData")
    public void loginWithDifferentDataSet(String email, String password, String expectedMessage){
        homePage = PageGenerator.getHomePage(driver);
        homePage.clickToLoginMenu();
        loginPage = PageGenerator.getLoginPage(driver);
        loginPage.enterToEmailTextbox(email);
        loginPage.enterToPasswordTextbox(password);
        loginPage.clickToLoginButton();
        if(expectedMessage.equals("Wrong email")){
            verifyEquals(loginPage.getEmailErrorMsg(),expectedMessage);
        } else if (expectedMessage.equals("Please enter your email")){
            verifyEquals(loginPage.getEmailErrorMsg(),expectedMessage);
        } else if (expectedMessage.equals("No customer account found")) {
            verifyEquals(loginPage.getSubValidationErrorMsg(),expectedMessage);
        } else if (expectedMessage.equals("The credentials provided are incorrect")) {
            verifyEquals(loginPage.getSubValidationErrorMsg(),expectedMessage);
        } else if(expectedMessage.equals("Login was unsuccessful. Please correct the errors and try again.")){
            verifyEquals(loginPage.getValidationErrorMsg(),"Login was unsuccessful. Please correct the errors and try again.");
        }
        else{
            homePage = PageGenerator.getHomePage(driver);
            verifyTrue(homePage.isMyAccountDisplayed());
            homePage.clickToLogoutButton();
        }

    }

    @AfterClass
    public void afterClass(){
        closeBrowserDriver();
    }
}
