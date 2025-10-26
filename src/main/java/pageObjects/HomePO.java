package pageObjects;

import common.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import pageUIs.BasePUI;
import pageUIs.HomePUI;

public class HomePO extends BasePage {
    WebDriver driver;

    public HomePO(WebDriver driver) {
        this.driver = driver;
    }

    public void clickToRegisterMenu() {
        waitForElementVisible(driver,HomePUI.NAV_REGISTER_BTN);
        clickToElement(driver,HomePUI.NAV_REGISTER_BTN);
    }

    public void clickToLoginMenu() {
        waitForElementVisible(driver, HomePUI.NAV_LOGIN_BTN);
        clickToElement(driver,HomePUI.NAV_LOGIN_BTN);
    }

    public boolean isMyAccountDisplayed() {
        waitForElementVisible(driver, HomePUI.NAV_MY_ACCOUNT_BTN);
        return isElementDisplayed(driver, HomePUI.NAV_MY_ACCOUNT_BTN);
    }

    public void openMyAccount() {
        waitForElementVisible(driver, HomePUI.NAV_MY_ACCOUNT_BTN);
        clickToElement(driver, HomePUI.NAV_MY_ACCOUNT_BTN);
    }

    public void selectItemInSubMenu(String category, String subCategory) {
        waitForElementVisible(driver, BasePUI.DYNAMIC_CATEGORY_MENU,category);
        new Actions(driver).moveToElement(getElement(driver, BasePUI.DYNAMIC_CATEGORY_MENU,category)).perform();
        waitForElementVisible(driver, BasePUI.DYNAMIC_SUB_CATEGORY_MENU,subCategory);
        clickToElement(driver, BasePUI.DYNAMIC_SUB_CATEGORY_MENU,subCategory);
    }

    public void clickToLogoutButton() {
        waitForElementVisible(driver, HomePUI.NAV_LOGOUT_BTN);
        clickToElement(driver,HomePUI.NAV_LOGOUT_BTN);
    }
}
