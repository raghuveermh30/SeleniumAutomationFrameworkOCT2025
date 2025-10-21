package com.qa.opencart.tests;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.AppConstants;
import com.qa.opencart.utils.ExcelUtil;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import software.amazon.awssdk.services.s3.endpoints.internal.Value;

import java.util.Map;

public class ProductInfoPageTest extends BaseTest {

    @BeforeClass
    public void doLogin() {
        homePage = loginPage.doLogin(properties.getProperty("username"), properties.getProperty("password"));
    }

    @Test(dataProvider = "getProductSearchData")
    public void productSearchHeaderTest(String seachKey, String productName) {
        ChainTestListener.log(seachKey + " : " + productName);
        searchResultsPage = homePage.doSearch(seachKey);
        Assert.assertTrue(searchResultsPage.getProductResultsCount() > 0);
        productInfoPage = searchResultsPage.selectProduct(productName);
        String actualProductHeader = productInfoPage.getProductHeader();
        Assert.assertEquals(actualProductHeader, productName);
    }

    @DataProvider
    public Object[][] getProductSearchData() {
        return new Object[][]{
                {"macbook", "MacBook Pro"},
                {"macbook", "MacBook Air"},
                {"imac", "iMac"},
                {"samsung", "Samsung SyncMaster 941BW"},
                {"samsung", "Samsung Galaxy Tab 10.1"}
        };
    }

    @Test(priority = Integer.MAX_VALUE)
    public void logoutFromApplication() {
        searchResultsPage = homePage.doSearch("macbook");
        productInfoPage = searchResultsPage.selectProduct("MacBook Pro");
        String actualProductHeader = productInfoPage.getProductHeader();
        Assert.assertEquals(actualProductHeader, "MacBook Pro");
        logoutPage = productInfoPage.getMyAccountListAndLogout();
        // Assert.assertTrue(logoutPage.accountLogoutDisplayed());
    }

    @DataProvider
    public Object[][] getProductImageData() {
        return new Object[][]{
                {"macbook", "MacBook Pro", 4},
                {"macbook", "MacBook Air", 4},
                {"imac", "iMac", 3},
                {"samsung", "Samsung SyncMaster 941BW", 1},
                {"samsung", "Samsung Galaxy Tab 10.1", 7}
        };
    }

    @DataProvider
    public Object[][] getProductImageSheetData() {
        return ExcelUtil.getTestData(AppConstants.PRODUCT_SHEET_NAME);
    }

    @Test(dataProvider = "getProductImageSheetData")
    public void productImagesCountTest(String searchKey, String productName, String expectedImageCount) {
        searchResultsPage = homePage.doSearch(searchKey);
        productInfoPage = searchResultsPage.selectProduct(productName);
        int actualProductImagesCount = productInfoPage.getProductImagesCount();
        Assert.assertEquals(actualProductImagesCount, Integer.parseInt(expectedImageCount));
    }

    @Test
    public void getProductInfoTest() {
        searchResultsPage = homePage.doSearch("macbook");
        productInfoPage = searchResultsPage.selectProduct("MacBook Pro");
        Map<String, String> actualProductInfoMap = productInfoPage.getProductInfo();
        actualProductInfoMap.forEach((K, V) -> System.out.println(K + " : " + V));

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(actualProductInfoMap.get("Brand"), "Apple");
        softAssert.assertEquals(actualProductInfoMap.get("Availability"), "Out Of Stock");
        softAssert.assertEquals(actualProductInfoMap.get("Product Code"), "Product 18");
        softAssert.assertEquals(actualProductInfoMap.get("header"), "MacBook Pro");
        softAssert.assertEquals(actualProductInfoMap.get("Reward Points"), "800");
        softAssert.assertEquals(actualProductInfoMap.get("price"), "$2,000.00");
        softAssert.assertEquals(actualProductInfoMap.get("ExTax"), "$2,000.00");
        softAssert.assertEquals(actualProductInfoMap.get("imagesCount"), "4");
        softAssert.assertAll();
    }


}
