package pageObjects;

import common.BasePage;
import org.openqa.selenium.WebDriver;

public class MyAccountPO extends BasePage {
    private WebDriver driver;

    public MyAccountPO(WebDriver driver) {
        this.driver = driver;
    }

    public SidebarComponent getSidebarComponent(){
        return new SidebarComponent(driver);
    }

}
