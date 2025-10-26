package pageObjects;

import common.BasePage;
import org.openqa.selenium.WebDriver;
import pageUIs.LoginPUI;

public class LoginPO extends BasePage {

    WebDriver driver;

    public LoginPO(WebDriver driver) {
        this.driver = driver;
    }

    public void clickToLoginButton() {
        waitForElementVisible(driver, LoginPUI.LOGIN_BTN);
        clickToElement(driver,LoginPUI.LOGIN_BTN);
    }

    public String getEmailErrorMsg() {
        waitForElementVisible(driver, LoginPUI.EMAIL_ERROR_MSG);
        return getElementText(driver, LoginPUI.EMAIL_ERROR_MSG);
    }

    public void enterToEmailTextbox(String invalidEmailAddress) {
        waitForElementVisible(driver, LoginPUI.EMAIL_TEXTBOX);
        clearElementText(driver,LoginPUI.EMAIL_TEXTBOX);
        sendKeyToElement(driver,LoginPUI.EMAIL_TEXTBOX,invalidEmailAddress);
    }

    public void enterToPasswordTextbox(String password) {
        waitForElementVisible(driver, LoginPUI.PASSWORD_TEXTBOX);
        clearElementText(driver,LoginPUI.PASSWORD_TEXTBOX);
        sendKeyToElement(driver,LoginPUI.PASSWORD_TEXTBOX,password);
    }

    public String getValidationErrorMsg() {
        waitForElementVisible(driver, LoginPUI.VALIDATION_ERROR_MSG);
        return getElementText(driver, LoginPUI.VALIDATION_ERROR_MSG);
    }

    public String getSubValidationErrorMsg() {
        waitForElementVisible(driver, LoginPUI.SUB_VALIDATION_ERROR_MSG);
        return getElementText(driver, LoginPUI.SUB_VALIDATION_ERROR_MSG);
    }
}
