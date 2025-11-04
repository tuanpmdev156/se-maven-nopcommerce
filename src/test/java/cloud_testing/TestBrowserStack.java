package cloud_testing;

import common.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.net.MalformedURLException;

public class TestBrowserStack extends BaseTest {

    @Parameters({"browser", "url", "osName", "osVersion", "browserVersion"})
    @BeforeClass
    public void beforeClass(String browserName,String url,String osName,String osVersion, String browserVersion) throws MalformedURLException {
        driver = getBrowserDriver(browserName,url,osName,osVersion,browserVersion);
    }

    @Test
    public void addProductToCart(){
        // Check the title
        Assert.assertTrue(driver.getTitle().matches("StackDemo"));

        // Save the text of the product for later verify
        String productOnScreenText = driver.findElement(By.xpath("//*[@id=\"1\"]/p")).getText();
        // Click on add to cart button
        driver.findElement(By.xpath("//*[@id=\"1\"]/div[4]")).click();

        // See if the cart is opened or not
        Assert.assertTrue(driver.findElement(By.cssSelector(".float\\-cart__content")).isDisplayed());

        // Check the product inside the cart is same as of the main page
        String productOnCartText = driver.findElement(By.xpath("//*[@id=\"__next\"]/div/div/div[2]/div[2]/div[2]/div/div[3]/p[1]")).getText();
        Assert.assertEquals(productOnScreenText, productOnCartText);
    }

    @Test
    public void openNopCommerce(){
        driver.get("https://demo.nopcommerce.com/");
    }

    @AfterClass
    public void afterClass(){
        driver.quit();
    }




    private WebDriver driver;
}
