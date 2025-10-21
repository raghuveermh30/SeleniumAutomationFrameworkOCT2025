package com.qa.opencart.pages;

import com.qa.opencart.constants.AppConstants;
import com.qa.opencart.utils.ElementUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchResultsPage {

    private final WebDriver driver;
    private final ElementUtil elementUtil;

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
        elementUtil = new ElementUtil(driver);
    }

    private final By productResults = By.xpath("//div[@class='product-thumb']");


    public int getProductResultsCount() {
        int resultCount = elementUtil.waitForElementsToVisible(productResults, AppConstants.MEDIUM_TIME_OUT).size();
        System.out.println("Product Results count is : "+resultCount);
        return resultCount;
    }

    public ProductInfoPage selectProduct(String productName){
        System.out.println("Product name is : " +productName);
        elementUtil.doClick(By.linkText(productName));
        return new ProductInfoPage(driver);
    }
}
