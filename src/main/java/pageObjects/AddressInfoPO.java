package pageObjects;

import common.BasePage;
import org.openqa.selenium.WebDriver;
import pageUIs.AddressInfoPUI;

public class AddressInfoPO extends BasePage {
    private WebDriver driver;

    public AddressInfoPO(WebDriver driver) {
        this.driver = driver;
    }

    public void clickToAddNewAddressBtn() {
        waitForElementClickable(driver, AddressInfoPUI.ADDRESS_ADD_NEW_BTN);
        clickToElement(driver,AddressInfoPUI.ADDRESS_ADD_NEW_BTN);
    }

    public void enterToFirstNameTexbox(String firstName) {
        waitForElementVisible(driver,AddressInfoPUI.FIRST_NAME_TEXTBOX);
        sendKeyToElement(driver,AddressInfoPUI.FIRST_NAME_TEXTBOX,firstName);
    }

    public void enterToLastNameTexbox(String lastName) {
        waitForElementVisible(driver,AddressInfoPUI.LAST_NAME_TEXTBOX);
        sendKeyToElement(driver,AddressInfoPUI.LAST_NAME_TEXTBOX,lastName);
    }

    public void enterToEmailTexbox(String mail) {
        waitForElementVisible(driver,AddressInfoPUI.EMAIL_TEXTBOX);
        sendKeyToElement(driver,AddressInfoPUI.EMAIL_TEXTBOX,mail);
    }

    public void enterToCompanyTexbox(String company) {
        waitForElementVisible(driver,AddressInfoPUI.COMPANY_TEXTBOX);
        sendKeyToElement(driver,AddressInfoPUI.COMPANY_TEXTBOX,company);
    }

    public void selectCountryDropdown(String country) {
        waitForElementVisible(driver,AddressInfoPUI.COUNTRY_TEXTBOX);
        sendKeyToElement(driver,AddressInfoPUI.COUNTRY_TEXTBOX,country);
    }

    public void selectStateDropdown(String state) {
        waitForElementVisible(driver, AddressInfoPUI.STATE_DROPDOWN);
        selectItemInDropdown(driver,AddressInfoPUI.STATE_DROPDOWN,state);
    }

    public void enterToCityTexbox(String city) {
        waitForElementVisible(driver,AddressInfoPUI.CITY_TEXTBOX);
        sendKeyToElement(driver,AddressInfoPUI.CITY_TEXTBOX,city);
    }

    public void enterToAddress1Texbox(String address1) {
        waitForElementVisible(driver,AddressInfoPUI.ADDRESS_1_TEXTBOX);
        sendKeyToElement(driver,AddressInfoPUI.ADDRESS_1_TEXTBOX,address1);
    }

    public void enterToAddress2Texbox(String address2) {
        waitForElementVisible(driver,AddressInfoPUI.ADDRESS_2_TEXTBOX);
        sendKeyToElement(driver,AddressInfoPUI.ADDRESS_2_TEXTBOX,address2);
    }

    public void enterToPostalCodeTexbox(String postalCode) {
        waitForElementVisible(driver,AddressInfoPUI.POSTAL_CODE_TEXTBOX);
        sendKeyToElement(driver,AddressInfoPUI.POSTAL_CODE_TEXTBOX,postalCode);
    }

    public void enterToPhoneNumberTexbox(String phoneNumber) {
        waitForElementVisible(driver,AddressInfoPUI.PHONE_NUMBER_TEXTBOX);
        sendKeyToElement(driver,AddressInfoPUI.PHONE_NUMBER_TEXTBOX,phoneNumber);
    }

    public void enterToFaxNumberTexbox(String faxNumber) {
        waitForElementVisible(driver,AddressInfoPUI.FAX_NUMBER_TEXTBOX);
        sendKeyToElement(driver,AddressInfoPUI.FAX_NUMBER_TEXTBOX,faxNumber);
    }

    public void clickToSaveAddressBtn() {
        waitForElementClickable(driver, AddressInfoPUI.SAVE_ADDRESS_BTN);
        clickToElement(driver, AddressInfoPUI.SAVE_ADDRESS_BTN);
    }


    public boolean isAddNewAddressNotificationDisplayed() {
        waitForElementVisible(driver, AddressInfoPUI.ADD_ADDRESS_SUCCESS_MSG);
        return isElementDisplayed(driver, AddressInfoPUI.ADD_ADDRESS_SUCCESS_MSG);
    }

    public String getFullNameValue() {
        waitForElementVisible(driver, AddressInfoPUI.ADDRESS_INFO_FULL_NAME);
        return getElementText(driver,AddressInfoPUI.ADDRESS_INFO_FULL_NAME);
    }

    public String getEmailValue() {
        waitForElementVisible(driver, AddressInfoPUI.ADDRESS_INFO_EMAIL);
        return getElementText(driver,AddressInfoPUI.ADDRESS_INFO_EMAIL);
    }

    public String getCompanyValue() {
        waitForElementVisible(driver, AddressInfoPUI.ADDRESS_INFO_COMPANY);
        return getElementText(driver,AddressInfoPUI.ADDRESS_INFO_COMPANY);
    }

    public String getCountryValue() {
        waitForElementVisible(driver, AddressInfoPUI.ADDRESS_INFO_COUNTRY);
        return getElementText(driver,AddressInfoPUI.ADDRESS_INFO_COUNTRY);
    }

    public String getStateValue() {
        waitForElementVisible(driver, AddressInfoPUI.ADDRESS_INFO_STATE);
        return getElementText(driver,AddressInfoPUI.ADDRESS_INFO_STATE);
    }

    public String getCityValue() {
        waitForElementVisible(driver, AddressInfoPUI.ADDRESS_INFO_CITY);
        return getElementText(driver,AddressInfoPUI.ADDRESS_INFO_CITY);
    }

    public String getAddress1Value() {
        waitForElementVisible(driver, AddressInfoPUI.ADDRESS_INFO_ADDRESS_1);
        return getElementText(driver,AddressInfoPUI.ADDRESS_INFO_ADDRESS_1);
    }

    public String getAddress2Value() {
        waitForElementVisible(driver, AddressInfoPUI.ADDRESS_INFO_ADDRESS_2);
        return getElementText(driver,AddressInfoPUI.ADDRESS_INFO_ADDRESS_2);
    }

    public String getPostalCodeValue() {
        waitForElementVisible(driver, AddressInfoPUI.ADDRESS_INFO_POSTAL_CODE);
        return getElementText(driver,AddressInfoPUI.ADDRESS_INFO_POSTAL_CODE);
    }

    public String getPhoneNumberValue() {
        waitForElementVisible(driver, AddressInfoPUI.ADDRESS_INFO_PHONE_NUMBER);
        return getElementText(driver,AddressInfoPUI.ADDRESS_INFO_PHONE_NUMBER);
    }

    public String getFaxNumberValue() {
        waitForElementVisible(driver, AddressInfoPUI.ADDRESS_INFO_FAX_NUMBER);
        return getElementText(driver,AddressInfoPUI.ADDRESS_INFO_FAX_NUMBER);
    }
}
