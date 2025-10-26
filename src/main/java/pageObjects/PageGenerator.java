package pageObjects;

import org.openqa.selenium.WebDriver;

public class PageGenerator {
    public static HomePO getHomePage(WebDriver driver){
        return new HomePO(driver);
    }
    public static RegisterPO getRegisterPage(WebDriver driver){
        return new RegisterPO(driver);
    }
    public static LoginPO getLoginPage(WebDriver driver) {
        return new LoginPO(driver);
    }
    public static MyAccountPO getMyAccountPage(WebDriver driver) {
        return new MyAccountPO(driver);
    }

    public static NotebookPO getNotebooksPage(WebDriver driver) {
        return new NotebookPO(driver);
    }
}
