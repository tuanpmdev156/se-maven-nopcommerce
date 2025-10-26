package pageObjects;

import common.BasePage;
import org.openqa.selenium.WebDriver;
import pageUIs.RegisterPUI;

public class RegisterPO extends BasePage {
    WebDriver driver;

    public RegisterPO(WebDriver driver) {
        this.driver = driver;
    }

    public void clickToRegisterButton() {
        waitForElementVisible(driver, RegisterPUI.REGISTER_BTN);
        clickToElement(driver,RegisterPUI.REGISTER_BTN);
    }

    public String getFirstNameErrorMsg() {
        waitForElementVisible(driver, RegisterPUI.FIRST_NAME_ERROR_MSG);
        return getElementText(driver,RegisterPUI.FIRST_NAME_ERROR_MSG);
    }

    public String getLastNameErrorMsg() {
        waitForElementVisible(driver, RegisterPUI.LAST_NAME_ERROR_MSG);
        return getElementText(driver,RegisterPUI.LAST_NAME_ERROR_MSG);
    }

    public String getEmailErrorMsg() {
        waitForElementVisible(driver, RegisterPUI.EMAIL_ERROR_MSG);
        return getElementText(driver,RegisterPUI.EMAIL_ERROR_MSG);
    }

    public String getRequiredPasswordErrorMsg() {
        waitForElementVisible(driver, RegisterPUI.CONFIRM_PASSWORD_ERROR_MSG);
        return getElementText(driver, RegisterPUI.CONFIRM_PASSWORD_ERROR_MSG);
    }

    public void enterToEmailTextbox(String email) {
        waitForElementClickable(driver, RegisterPUI.EMAIL_TEXTBOX);
        clearElementText(driver, RegisterPUI.EMAIL_TEXTBOX);
        sendKeyToElement(driver,RegisterPUI.EMAIL_TEXTBOX,email);
    }

    public void enterToFirstNameTextbox(String firstName) {
        waitForElementVisible(driver, RegisterPUI.FIRST_NAME_TEXTBOX);
        clearElementText(driver, RegisterPUI.FIRST_NAME_TEXTBOX);
        sendKeyToElement(driver,RegisterPUI.FIRST_NAME_TEXTBOX,firstName);

    }

    public void enterToLastNameTextbox(String lastName) {
        waitForElementVisible(driver, RegisterPUI.LAST_NAME_TEXTBOX);
        clearElementText(driver, RegisterPUI.LAST_NAME_TEXTBOX);
        sendKeyToElement(driver,RegisterPUI.LAST_NAME_TEXTBOX,lastName);
    }

    public void enterToPasswordTextbox(String password) {
        waitForElementVisible(driver, RegisterPUI.PASSWORD_TEXTBOX);
        clearElementText(driver, RegisterPUI.PASSWORD_TEXTBOX);
        sendKeyToElement(driver,RegisterPUI.PASSWORD_TEXTBOX,password);
    }

    public void enterToConfirmPasswordTextbox(String password) {
        waitForElementVisible(driver, RegisterPUI.CONFIRM_PASSWORD_TEXTBOX);
        clearElementText(driver, RegisterPUI.CONFIRM_PASSWORD_TEXTBOX);
        sendKeyToElement(driver,RegisterPUI.CONFIRM_PASSWORD_TEXTBOX,password);
    }


    public String getRegistrationSuccessMsg() {
        waitForElementVisible(driver, RegisterPUI.REGISTRATION_SUCCESS_MSG);
        return getElementText(driver, RegisterPUI.REGISTRATION_SUCCESS_MSG);
    }

    public Object getValidationSummaryError() {
        waitForElementVisible(driver, RegisterPUI.REGISTRATION_VALIDATION_SUMMARY_ERROR_MSG);
        return getElementText(driver, RegisterPUI.REGISTRATION_VALIDATION_SUMMARY_ERROR_MSG);
    }

    public String getPasswordRuleErrorMsg() {
        waitForElementVisible(driver, RegisterPUI.PASSWORD_ERROR_MSG);
        return getElementText(driver, RegisterPUI.PASSWORD_ERROR_MSG);
    }

    public String getConfirmPasswordErrorMsg() {
        waitForElementVisible(driver, RegisterPUI.CONFIRM_PASSWORD_ERROR_MSG);
        return getElementText(driver, RegisterPUI.CONFIRM_PASSWORD_ERROR_MSG);
    }
}
