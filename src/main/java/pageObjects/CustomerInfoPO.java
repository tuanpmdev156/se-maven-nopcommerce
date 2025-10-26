package pageObjects;

import common.BasePage;
import org.openqa.selenium.WebDriver;
import pageUIs.CustomerInfoPUI;

public class CustomerInfoPO extends BasePage {

    private WebDriver driver;

    public CustomerInfoPO(WebDriver driver) {
        this.driver = driver;
    }


    public void checkToGenderRadioBtn(String gender) {
        waitForElementVisible(driver, CustomerInfoPUI.GENDER_RADIO_BTN,gender);
        checkToCheckboxOrRadio(driver,CustomerInfoPUI.GENDER_RADIO_BTN,gender);
    }

    public void enterToFirstNameTextbox(String firstName) {
        waitForElementVisible(driver, CustomerInfoPUI.FIRST_NAME_TEXTBOX);
        clearElementText(driver, CustomerInfoPUI.FIRST_NAME_TEXTBOX);
        sendKeyToElement(driver, CustomerInfoPUI.FIRST_NAME_TEXTBOX,firstName);
    }

    public void enterToLastNameTextbox(String lastName) {
        waitForElementVisible(driver, CustomerInfoPUI.LAST_NAME_TEXTBOX);
        clearElementText(driver, CustomerInfoPUI.LAST_NAME_TEXTBOX);
        sendKeyToElement(driver, CustomerInfoPUI.LAST_NAME_TEXTBOX,lastName);
    }

    public void enterCompanyNameTextbox(String companyName) {
        waitForElementVisible(driver, CustomerInfoPUI.COMPANY_NAME_TEXTBOX);
        clearElementText(driver, CustomerInfoPUI.COMPANY_NAME_TEXTBOX);
        sendKeyToElement(driver, CustomerInfoPUI.COMPANY_NAME_TEXTBOX,companyName);
    }

    public void clickToSaveCustomerInfoBtn() {
        waitForElementClickable(driver, CustomerInfoPUI.SAVE_CUSTOMER_INFO_BTN);
        clickToElement(driver, CustomerInfoPUI.SAVE_CUSTOMER_INFO_BTN);
    }

    public String getCustomerGender(String gender) {
        waitForElementVisible(driver, CustomerInfoPUI.GENDER_RADIO_BTN,gender);
        return getElementText(driver, CustomerInfoPUI.GENDER_RADIO_BTN,gender);
    }

    public String getCustomerFirstName() {
        waitForElementVisible(driver, CustomerInfoPUI.FIRST_NAME_TEXTBOX);
        return getElementText(driver, CustomerInfoPUI.FIRST_NAME_TEXTBOX);
    }

    public String getCustomerLastName() {
        waitForElementVisible(driver, CustomerInfoPUI.LAST_NAME_TEXTBOX);
        return getElementText(driver, CustomerInfoPUI.LAST_NAME_TEXTBOX);
    }

    public String getCustomerCompanyName() {
        waitForElementVisible(driver, CustomerInfoPUI.COMPANY_NAME_TEXTBOX);
        return getElementText(driver, CustomerInfoPUI.COMPANY_NAME_TEXTBOX);
    }

}
