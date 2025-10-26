package pageObjects;

import common.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pageUIs.BasePUI;
import pageUIs.NotebookPUI;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class NotebookPO extends BasePage {
    private WebDriver driver;

    public NotebookPO(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isProductNameSortedAscending(WebDriver driver, String locator) {

        waitForElementInvisible(driver, NotebookPUI.PRODUCT_LIST_LOADING_ICON);

        waitForElementVisible(driver,locator);

        ArrayList<String> arrayList = new ArrayList<>();

        List<WebElement> elementList = getListElement(driver,locator);

        for(WebElement element: elementList){
            arrayList.add(element.getText());
        }

        ArrayList<String> sortedList = new ArrayList<>();
        for(String child : arrayList){
            sortedList.add(child);
        }
        Collections.sort(sortedList);

        return sortedList.equals(arrayList);
    }

    public void selectSortBy(String sortBy) {
        waitForElementClickable(driver,BasePUI.SORT_BY_DROPDOWN);
        selectItemInDropdown(driver, BasePUI.SORT_BY_DROPDOWN, sortBy);
    }

    public boolean isProductNameSortedDescending(WebDriver driver, String locator) {

        waitForElementInvisible(driver, NotebookPUI.PRODUCT_LIST_LOADING_ICON);

        waitForElementVisible(driver,locator);

        ArrayList<String> arrayList = new ArrayList<>();

        List<WebElement> elementList = getListElement(driver,locator);

        for(WebElement element: elementList){
            arrayList.add(element.getText());
        }

        ArrayList<String> sortedList = new ArrayList<>();
        for(String child : arrayList){
            sortedList.add(child);
        }
        Collections.sort(sortedList);
        Collections.reverse(sortedList);

        return sortedList.equals(arrayList);
    }

    public boolean isProductPriceSortedAscending(WebDriver driver, String locator) {

        waitForElementInvisible(driver, NotebookPUI.PRODUCT_LIST_LOADING_ICON);

        waitForElementVisible(driver,locator);

        ArrayList<String> arrayList = new ArrayList<>();

        List<WebElement> elementList = getListElement(driver,locator);

        for(WebElement element: elementList){
                arrayList.add(element.getText());
        }

        ArrayList<String> sortedList = new ArrayList<>();
        for(String child : arrayList){
            sortedList.add(child);
        }
        Collections.sort(sortedList);

        return arrayList.equals(sortedList);
    }

    public boolean isProductPriceSortedDescending(WebDriver driver, String locator) {
        waitForElementInvisible(driver, NotebookPUI.PRODUCT_LIST_LOADING_ICON);

        waitForElementVisible(driver,locator);

        ArrayList<String> arrayList = new ArrayList<>();

        List<WebElement> elementList = getListElement(driver,locator);

        for(WebElement element: elementList){
            arrayList.add(element.getText());
        }

        ArrayList<String> sortedList = new ArrayList<>();
        for(String child : arrayList){
            sortedList.add(child);
        }
        Collections.sort(sortedList);
        Collections.reverse(sortedList);

        return arrayList.equals(sortedList);
    }

    public void selectDisplayNumberOfProductPerPage(String number) {
        waitForElementClickable(driver,BasePUI.DISPLAY_PER_PAGE_DROPDOWN);
        selectItemInDropdown(driver, BasePUI.DISPLAY_PER_PAGE_DROPDOWN, number);
    }

    public boolean isProductDisplayPerPage(WebDriver driver, String locator,  String number) {
        waitForElementInvisible(driver, NotebookPUI.PRODUCT_LIST_LOADING_ICON);
        List<WebElement> elementList = getListElement(driver,locator);
        return elementList.size() <= Integer.parseInt(number);
    }

    public boolean isNextPageIconDisplayed() {
        return isElementDisplayed(driver, NotebookPUI.NEXT_PAGE_ICON);
    }

    public void moveToNextPage(String pageNumber) {
        waitForElementClickable(driver, NotebookPUI.DYNAMIC_PAGE_NUMBER,pageNumber);
        clickToElement(driver, NotebookPUI.DYNAMIC_PAGE_NUMBER,pageNumber);
    }

    public boolean isPreviousPageIconDisplayed() {
        return isElementDisplayed(driver, NotebookPUI.PREVIOUS_PAGE_ICON);
    }

    public boolean isPagingNotDisplayed() {
        return isElementUndisplayed(driver, NotebookPUI.PRODUCT_PAGING);
    }
}
