package pageObjects;

import common.BasePage;
import org.openqa.selenium.WebDriver;
import pageUIs.MyAccountPUI;

public class SidebarComponent extends BasePage {
    private WebDriver driver;

    public SidebarComponent(WebDriver driver) {
        this.driver = driver;
    }

    public CustomerInfoPO getCustomerInfoPage() {
        waitForElementClickable(driver, MyAccountPUI.CUSTOMER_INFO_LINK);
        clickToElement(driver,MyAccountPUI.CUSTOMER_INFO_LINK);
        return new CustomerInfoPO(driver);
    }

    public AddressInfoPO getAddressInfoPage() {
        waitForElementClickable(driver, MyAccountPUI.ADDRESS_LINK);
        clickToElement(driver,MyAccountPUI.ADDRESS_LINK);
        return new AddressInfoPO(driver);
    }

}
