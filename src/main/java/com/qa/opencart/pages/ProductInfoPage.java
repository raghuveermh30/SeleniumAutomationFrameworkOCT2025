package com.qa.opencart.pages;

import com.qa.opencart.constants.AppConstants;
import com.qa.opencart.utils.ElementUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.*;

public class ProductInfoPage {

    private final WebDriver driver;
    private final ElementUtil elementUtil;
    private Map<String, String> productInfoMap;

    public ProductInfoPage(WebDriver driver) {
        this.driver = driver;
        elementUtil = new ElementUtil(driver);
    }

    //1. By Locators
    private final By productHeader = By.tagName("h1");
    private final By myAccount = By.xpath("//span[text() = 'My Account']");
    private final By myAccountDropDown = By.xpath("//ul[@class = 'dropdown-menu dropdown-menu-right']/li");
    private By productImages = By.cssSelector("ul.thumbnails li");
    private By productMetaData = By.xpath("(//div[@class='col-sm-4']//ul[@class= 'list-unstyled'])[1]/li");
    private By productPriceData = By.xpath("(//div[@class='col-sm-4']//ul[@class= 'list-unstyled'])[2]/li");
    private By productQuantity = By.id("input-quantity");
    private By addToCart = By.xpath("//button[@id = 'button-cart']");
    private By cartMessage = By.xpath("//*[contains(text(), 'Success: You have added')]");
    private By shoppingCartBtn = By.linkText("shopping cart");

    //2. Search page actions
    public String getSearchPageTitle() {
        String title = driver.getTitle();

        System.out.println("Home Page Title --> " + title);
        return title;
    }

    public String getSearchPageUrl() {
        String url = driver.getCurrentUrl();
        System.out.println("Search Page Title --> " + url);
        return url;
    }

    public String getProductHeader() {
        String product = elementUtil.doElementGetText(productHeader);
        System.out.println("Product Header is : " + product);
        return product;
    }

    public LogoutPage getMyAccountListAndLogout() {
        driver.findElement(myAccount).click();
        try {
            Thread.sleep(3000L);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        List<WebElement> elements = driver.findElements(myAccountDropDown);

        for (WebElement ele : elements) {
            String text = ele.getText();
            if (text.contains("Logout")) {
                ele.click();
                break;
            }
        }
        return new LogoutPage(driver);
    }

    public int getProductImagesCount() {
        int imagesCount = elementUtil.waitForElementsToBePresent(productImages, AppConstants.DEFAULT_TIME_OUT).size();
        System.out.println(getProductHeader() + " has total images: " + imagesCount);
        return imagesCount;
    }

    /*
     * Get the product information and store it in a map
     * Get the product metadata: header, images count, price, ex-tax
     * @return
     */
    public Map<String, String> getProductInfo() {
        //productInfoMap = new HashMap<String, String>();
        productInfoMap = new TreeMap<>();
        //productMap = new LinkedHashMap<>(); //It will maintain the Indexing order
        // productMap = new TreeMap<>(); //All the keys should be in the sorted/alphabetical order
        productInfoMap.put("header", getProductHeader());
        productInfoMap.put("imagesCount", String.valueOf(getProductImagesCount()));
        getProductMetaData();
        getProductPriceData();
        System.out.println("Product Info Map : " + productInfoMap);
        return productInfoMap;
    }

    private void getProductMetaData() {
        List<WebElement> productMetaList = elementUtil.waitForElementsToBePresent(productMetaData, AppConstants.DEFAULT_TIME_OUT);

        for (WebElement element : productMetaList) {
            String metaText = element.getText();
            String [] metaArray = metaText.split(":");
            String metaKey = metaArray[0].trim();
            String metaValue = metaArray[1].trim();
            productInfoMap.put(metaKey, metaValue);
        }
    }

    private void getProductPriceData() {
        List<WebElement> productPriceList = elementUtil.waitForElementsToBePresent(productPriceData, AppConstants.DEFAULT_TIME_OUT);
        String price = productPriceList.get(0).getText().trim();
        String exTax = productPriceList.get(1).getText().split(":")[1].trim();
        productInfoMap.put("price", price);
        productInfoMap.put("ExTax", exTax);
    }

    public void enterQuantity() {
        elementUtil.waitForElementVisible(productQuantity, AppConstants.DEFAULT_TIME_OUT);
        elementUtil.doSendKeys(productQuantity, "1");
    }

    public String addToCartAndVerifyCartMessage() {
        elementUtil.waitForElementVisible(addToCart, AppConstants.DEFAULT_TIME_OUT);
        elementUtil.doClick(addToCart);
        return elementUtil.doElementGetText(cartMessage);
    }

    public ShoppingCartPage clickShoppingCart() {
        elementUtil.doClick(shoppingCartBtn);
        return new ShoppingCartPage(driver);
    }

}
