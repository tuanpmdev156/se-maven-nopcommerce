package common;


import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

public class BasePage {
    public void openURL(WebDriver driver, String url){
        driver.get(url);
    }

    public String getPageTitle(WebDriver driver){
        return driver.getTitle();
    }

    public String getCurrentURL(WebDriver driver){
        return driver.getCurrentUrl();
    }

    public String getPageSource(WebDriver driver){
        return driver.getPageSource();
    }

    public void back(WebDriver driver){
        driver.navigate().back();
    }

    public void forward(WebDriver driver){
        driver.navigate().forward();
    }

    public void refresh(WebDriver driver){
        driver.navigate().refresh();
    }

    public Alert waitAlertPresence(WebDriver driver){
        return new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.alertIsPresent());
    }

    public void acceptAlert(WebDriver driver){
        waitAlertPresence(driver).accept();
    }

    public void cancelAlert(WebDriver driver){
        waitAlertPresence(driver).dismiss();
    }

    public String getTextAlert(WebDriver driver){
        return waitAlertPresence(driver).getText();
    }

    public void sendKeyToAlert(WebDriver driver, String keysToSend){
        waitAlertPresence(driver).sendKeys(keysToSend);
    }

    // Get the GUID of current browser window
    public String getWindowHandle(WebDriver driver){
        return driver.getWindowHandle();
    }

    public void switchToWindowByTitle(WebDriver driver, String windowTitle){
        for(String runWindow: driver.getWindowHandles()){
            driver.switchTo().window(runWindow);
            if(Objects.equals(driver.getTitle(), windowTitle)){
                break;
            }
        }
    }

    public By getByLocator(String locator){
        By by;
        String locatorType = locator.substring(0,locator.indexOf("=")).toUpperCase();
        String locatorValue = locator.substring(locator.indexOf("=") + 1);
        switch (locatorType){
            case "ID":
                by = By.id(locatorValue);
                break;
            case "XPATH":
                by = By.xpath(locatorValue);
                break;
            case "CSS":
                by = By.cssSelector(locatorValue);
                break;
            case "CLASS":
                by = By.className(locatorValue);
                break;
            case "NAME":
                by = By.name(locatorValue);
                break;
            default:
                throw new RuntimeException("Locator type is note supported");
        }
        return by;
    }

    private String castParameter(String locator, String... restParameter){
        return String.format(locator, (Object[]) restParameter);
    }

    public WebElement getElement(WebDriver driver, String locator){
        return driver.findElement(getByLocator(locator));
    }

    public WebElement getElement(WebDriver driver, String locator, String... value){
        return driver.findElement(getByLocator(castParameter(locator,value)));
    }

    public List<WebElement> getListElement(WebDriver driver, String locator){
        return driver.findElements(getByLocator(locator));
    }

    public List<WebElement> getListElement(WebDriver driver, String locator, String... value){
        return driver.findElements(getByLocator(castParameter(locator,value)));
    }

    public void clickToElement(WebDriver driver, String locator){
        getElement(driver,locator).click();
    }

    public void clickToElement(WebDriver driver, String locator, String ...value){
        getElement(driver,castParameter(locator,value)).click();
    }

    public void sendKeyToElement(WebDriver driver, String locator, String textValue){
        getElement(driver,locator).sendKeys(textValue);
    }

    public void sendKeyToElement(WebDriver driver, String locator, String textValue, String... value){
        getElement(driver, castParameter(locator,value)).sendKeys(textValue);
    }

    public void clearElementText(WebDriver driver, String locator){
        getElement(driver, locator).clear();
    }

    public void clearElementText(WebDriver driver,String locator, String... value){
        getElement(driver, castParameter(locator,value)).clear();
    }

    public String getElementText(WebDriver driver, String locator) {
        return getElement(driver, locator).getText();
    }

    public String getElementText(WebDriver driver, String locator, String... value){
        return getElement(driver, castParameter(locator,value)).getText();
    }

    public void checkToCheckboxOrRadio(WebDriver driver, String locator){
        if(!getElement(driver,locator).isSelected()){
            getElement(driver,locator).click();
        }
    }

    public void checkToCheckboxOrRadio(WebDriver driver, String locator, String... value){
        if(!getElement(driver, locator, value).isSelected()){
            getElement(driver, locator,value).click();
        }
    }

    public void uncheckToCheckboxOrRadio(WebDriver driver, String locator){
        if(getElement(driver,locator).isSelected()){
            getElement(driver,locator).click();
        }
    }

    public void uncheckToCheckboxOrRadio(WebDriver driver, String locator, String... value){
        if(getElement(driver, locator, value).isSelected()){
            getElement(driver, locator,value).click();
        }
    }

    public void selectItemInDropdown(WebDriver driver, String locator,String textValue){
        new Select(getElement(driver, locator)).selectByVisibleText(textValue);
    }

    public void selectItemInDropdown(WebDriver driver, String locator,String textValue, String... value){
        new Select(getElement(driver, castParameter(locator,value))).selectByVisibleText(textValue);
    }

    public String getSelectedItemInDropdown(WebDriver driver, String locator){
        return new Select(getElement(driver, locator)).getFirstSelectedOption().getText();
    }

    public boolean isElementDisplayed(WebDriver driver, String locator){
        return getElement(driver,locator).isDisplayed();
    }

    public boolean isElementDisplayed(WebDriver driver, String locator,String... value){
        return getElement(driver,locator,value).isDisplayed();
    }

    public void overrideGlobalTimeout(WebDriver driver, long timeOut){
        driver.manage().timeouts().implicitlyWait(timeOut, TimeUnit.SECONDS);
    }

    public boolean isElementUndisplayed(WebDriver driver, String locator){
        // Set timeout to short timeout to search element not in DOM
        overrideGlobalTimeout(driver,GlobalConstants.SHORT_TIMEOUT);
        List<WebElement> elements = getListElement(driver,locator);
        // Set timeout to long timeout for next steps
        overrideGlobalTimeout(driver,GlobalConstants.LONG_TIMEOUT);
        if(elements.size() == 0) {
            // Element not in DOM
            return true;
        }
        // Element in DOM but not visible/displayed
        else if(elements.size() > 0 && !elements.get(0).isDisplayed()){
            return true;
        }else {
        // Element ind DOM and visible
            return false;
        }

    }

    public void waitForElementVisible(WebDriver driver, String locator){
        new WebDriverWait(driver,Duration.ofSeconds(GlobalConstants.LONG_TIMEOUT))
                .until(ExpectedConditions.visibilityOfElementLocated(getByLocator(locator)));
    }
    public void waitForElementVisible(WebDriver driver, String locator, String... value){
        new WebDriverWait(driver,Duration.ofSeconds(GlobalConstants.LONG_TIMEOUT))
                .until(ExpectedConditions.visibilityOfElementLocated(getByLocator(castParameter(locator,value))));
    }
    public void waitForElementInvisible(WebDriver driver, String locator){
        new WebDriverWait(driver,Duration.ofSeconds(GlobalConstants.LONG_TIMEOUT))
                .until(ExpectedConditions.invisibilityOfElementLocated(getByLocator(locator)));
    }
    public void waitForElementInvisible(WebDriver driver, String locator, String... value){
        new WebDriverWait(driver,Duration.ofSeconds(GlobalConstants.LONG_TIMEOUT))
                .until(ExpectedConditions.invisibilityOfElementLocated(getByLocator(castParameter(locator,value))));
    }
    public void waitForElementClickable(WebDriver driver, String locator){
        new WebDriverWait(driver,Duration.ofSeconds(GlobalConstants.LONG_TIMEOUT))
                .until(ExpectedConditions.elementToBeClickable(getByLocator(locator)));
    }
    public void waitForElementClickable(WebDriver driver, String locator, String... value){
        new WebDriverWait(driver,Duration.ofSeconds(GlobalConstants.LONG_TIMEOUT))
                .until(ExpectedConditions.elementToBeClickable(getByLocator(castParameter(locator,value))));
    }

    public void sleepInSeconds(long timeInSecond){
        try {
            Thread.sleep(timeInSecond * 1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }







}