package user;

import common.BaseTest;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pageObjects.NotebookPO;
import pageObjects.PageGenerator;
import pageUIs.BasePUI;
import pageUIs.NotebookPUI;

public class User_04_Sort_Display_Paging extends BaseTest {
    @Parameters({"browser","url"})
    @BeforeClass
    public void beforeClass(String browserName, String url){
        driver = getBrowserDriver(browserName,url);
        // pre-condition login
        loginWithValidAccount();
    }


    @Test
    public void TC_01_Sort_With_Name_A_To_Z(){
        homePage = PageGenerator.getHomePage(driver);
        homePage.selectItemInSubMenu("Computers","Notebooks");
        noteBooksPage = PageGenerator.getNotebooksPage(driver);
        noteBooksPage.selectSortBy("Name: A to Z");
        verifyTrue(noteBooksPage.isProductNameSortedAscending(driver, BasePUI.LIST_PRODUCT_NAME));
    }


    @Test
    public void TC_02_Sort_With_Name_Z_To_A(){
        noteBooksPage.selectSortBy("Name: Z to A");
        verifyTrue(noteBooksPage.isProductNameSortedDescending(driver, BasePUI.LIST_PRODUCT_NAME));
    }
    @Test
    public void TC_03_Sort_With_Price_Low_To_High(){
        noteBooksPage.selectSortBy("Price: Low to High");
        verifyTrue(noteBooksPage.isProductPriceSortedAscending(driver, BasePUI.LIST_PRODUCT_PRICE));
    }
    @Test
    public void TC_04_Sort_With_Price_High_To_Low(){
        noteBooksPage.selectSortBy("Price: High to Low");
        verifyTrue(noteBooksPage.isProductPriceSortedDescending(driver, BasePUI.LIST_PRODUCT_PRICE));
    }

    @Test
    public void TC_05_Display_3_Products_Per_Page(){
        noteBooksPage.selectDisplayNumberOfProductPerPage("3");
        verifyTrue(noteBooksPage.isProductDisplayPerPage(driver, NotebookPUI.PRODUCT_LIST,"3"));
        verifyTrue(noteBooksPage.isNextPageIconDisplayed());
        noteBooksPage.moveToNextPage("2");
        verifyTrue(noteBooksPage.isPreviousPageIconDisplayed());
    }
    @Test
    public void TC_06_Display_6_Products_Per_Page(){
        noteBooksPage.selectDisplayNumberOfProductPerPage("6");
        verifyTrue(noteBooksPage.isProductDisplayPerPage(driver, NotebookPUI.PRODUCT_LIST,"6"));
        verifyTrue(noteBooksPage.isPagingNotDisplayed());;
    }
    @Test
    public void TC_07_Display_9_Products_Per_Page(){
        noteBooksPage.selectDisplayNumberOfProductPerPage("9");
        verifyTrue(noteBooksPage.isProductDisplayPerPage(driver, NotebookPUI.PRODUCT_LIST,"9"));
        verifyTrue(noteBooksPage.isPagingNotDisplayed());;
    }

    @AfterClass
    public void afterClass(){
        closeBrowserDriver();
    }


    private NotebookPO noteBooksPage;

}
