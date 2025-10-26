package user;

import common.BaseTest;
import common.data.User_Data;
import common.helper.StepLogger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pageObjects.*;

public class User_03_My_Account extends BaseTest {
    @Parameters({"browser","url"})
    @BeforeClass
    public void beforeClass(String browserName, String url){
        StepLogger.reset(); // reset to step 1
        StepLogger.logStep("BeforeClass", "Open URL");
        driver = getBrowserDriver(browserName,url);
        // pre-condition login
        loginWithValidAccount();
    }

    @Test
    public void TC_01_Update_Customer_Info(){
        homePage = PageGenerator.getHomePage(driver);
        homePage.openMyAccount();
        myAccountPage = PageGenerator.getMyAccountPage(driver);
        customerInfoPage = myAccountPage.getSidebarComponent().getCustomerInfoPage();
        customerInfoPage.checkToGenderRadioBtn(User_Data.UPDATE_GENDER);
        customerInfoPage.enterToFirstNameTextbox(User_Data.UPDATE_FIRST_NAME);
        customerInfoPage.enterToLastNameTextbox(User_Data.UPDATE_LAST_NAME);
        customerInfoPage.enterCompanyNameTextbox(User_Data.UPDATE_COMPANY_NAME);
        customerInfoPage.clickToSaveCustomerInfoBtn();
        verifyEquals(customerInfoPage.getCustomerGender(User_Data.UPDATE_GENDER),User_Data.UPDATE_GENDER);
        verifyEquals(customerInfoPage.getCustomerFirstName(),User_Data.UPDATE_FIRST_NAME);
        verifyEquals(customerInfoPage.getCustomerLastName(),User_Data.UPDATE_LAST_NAME);
        verifyEquals(customerInfoPage.getCustomerCompanyName(),User_Data.UPDATE_COMPANY_NAME);
    }

    @Test
    public void TC_02_Add_Address_Info(){
        addressInfoPage = myAccountPage.getSidebarComponent().getAddressInfoPage();
        addressInfoPage.clickToAddNewAddressBtn();
        addressInfoPage.enterToFirstNameTexbox("Automation");
        addressInfoPage.enterToLastNameTexbox("FC");
        addressInfoPage.enterToEmailTexbox("Automationfc.vn@gmail.com");
        addressInfoPage.enterToCompanyTexbox("Automation FC");
        addressInfoPage.selectCountryDropdown("Vietnam");
        addressInfoPage.selectStateDropdown("Hải Phòng");
        addressInfoPage.enterToCityTexbox("Da Nang");
        addressInfoPage.enterToAddress1Texbox("123/04 Le Lai");
        addressInfoPage.enterToAddress2Texbox("234/05 Hai Phong");
        addressInfoPage.enterToPostalCodeTexbox("550000");
        addressInfoPage.enterToPhoneNumberTexbox("0123456789");
        addressInfoPage.enterToFaxNumberTexbox("0987654321");
        addressInfoPage.clickToSaveAddressBtn();
        //verifyTrue(addressInfoPage.isAddNewAddressNotificationDisplayed());
        //verifyEquals(addressInfoPage.getFullNameValue(),"Automation FC");
        //verifyEquals(addressInfoPage.getEmailValue(),"Automation FC");
        //verifyEquals(addressInfoPage.getCompanyValue(),"Automation FC");
        //verifyEquals(addressInfoPage.getCountryValue(),"Automation FC");
        //verifyEquals(addressInfoPage.getStateValue(),"Automation FC");
        //verifyEquals(addressInfoPage.getCityValue(),"Automation FC");
        //verifyEquals(addressInfoPage.getAddress1Value(),"Automation FC");
        //verifyEquals(addressInfoPage.getAddress2Value(),"Automation FC");
        //verifyEquals(addressInfoPage.getPostalCodeValue(),"Automation FC");
        //verifyEquals(addressInfoPage.getPhoneNumberValue(),"Automation FC");
        //verifyEquals(addressInfoPage.getFaxNumberValue(),"Automation FC");
    }

    @AfterClass
    public void afterClass(){
        closeBrowserDriver();
    }

    private HomePO homePage;
    private MyAccountPO myAccountPage;
    private CustomerInfoPO customerInfoPage;
    private AddressInfoPO addressInfoPage;
    private WebDriver driver;
}
