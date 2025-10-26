package pageUIs;

public class BasePUI {
    public static final String DYNAMIC_CATEGORY_MENU = "xpath=//ul[@class='top-menu notmobile']//a[contains(text(),'%s')]";
    public static final String DYNAMIC_SUB_CATEGORY_MENU = "xpath=//ul[@class='top-menu notmobile']//ul//a[contains(text(),'%s')]";

    public static final String SORT_BY_DROPDOWN = "id=products-orderby";

    public static final String LIST_PRODUCT_NAME = "xpath=//div[@class='item-grid']//h2[@class='product-title']/a";
    public static final String LIST_PRODUCT_PRICE = "xpath=//div[@class='item-grid']//div[@class='prices']/span";
    public static final String DISPLAY_PER_PAGE_DROPDOWN = "id=products-pagesize";
}
