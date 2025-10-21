package com.qa.opencart.tests;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.AppConstants;
import com.qa.opencart.constants.AppErrors;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.util.List;


@Epic("SUP-12346 - Home Page Design for OpenCart Application")
@Story("SUP-101 - Home Page Features for OpenCart Application")
@Feature("SUP-2 - Home Page Test Features")
public class HomePageTest extends BaseTest {

    @BeforeClass
    public void doLogin() {
        homePage = loginPage.doLogin(properties.getProperty("username"), properties.getProperty("password"));
    }


    @Description("Home Page Title Test")
    @Severity(SeverityLevel.MINOR)
    @Owner("Raghuveer Hanumantharaya")
    @Test
    public void homePageTitleTest() {
        Assert.assertEquals(homePage.getHomePageTitle(), AppConstants.HOME_PAGE_TITLE, AppErrors.TITLE_MISMATCH_ERROR);
    }

    @Description("Home Page URL Test")
    @Severity(SeverityLevel.TRIVIAL)
    @Owner("Raghuveer Hanumantharaya")
    @Test
    public void homePageUrlTest() {
        Assert.assertTrue(homePage.getHomePageUrl().contains(AppConstants.HOME_PAGE_URL_FRACTION_VALUE));
    }

    @Description("Checking the Existence of Logout Link on Home Page")
    @Severity(SeverityLevel.NORMAL)
    @Owner("Naveen Automation Labs")
    @Test
    public void logoutLinkExist() {
        Assert.assertTrue(homePage.isLogoutLinkExist(), AppErrors.LOGOUT_LINK_NOT_FOUND_ERROR);
    }

    @Description("Checking the Existence of My Account Link on Home Page")
    @Severity(SeverityLevel.NORMAL)
    @Owner("Naveen Automation Labs")
    @Test
    public void headersTest() {
        List<String> actualHeaders = homePage.getHeaders();
        System.out.println("Home Page headers : " + actualHeaders);
    }

    @Description("Search Test on Home Page with different product keys")
    @Severity(SeverityLevel.CRITICAL)
    @Owner("Naveen Automation Labs")
    @Test(dataProvider = "getSearchData")
    public void searchTest(String searchKey, int resultCount) {
        searchResultsPage = homePage.doSearch(searchKey);

        Assert.assertTrue(searchResultsPage.getProductResultsCount() >= resultCount);
    }

    @DataProvider
    public Object[][] getSearchData() {
        return new Object[][]{
                {"macbook", 3},
                {"imac", 1},
                {"samsung", 2},
                {"canon", 1},
                {"airtel", 0}
        };
    }

    @DataProvider
    public Object[][] getFooterData() {
        return new Object[][]{
                {"Returns"},
                {"Contact Us"},
                {"My Account"},
                {"Wish List"},
                {"Affiliate"}
        };
    }

    @Description("Checking Important Footer Links on Home Page")
    @Severity(SeverityLevel.NORMAL)
    @Owner("Naveen Automation Labs")
    @Test(dataProvider = "getFooterData", description = "Checking Important Footer Links on Home Page", enabled = true)
    public void checkFooterLinkTest(String footerValue) {
        boolean flag = commonPage.checkFooterLink(footerValue);
        Assert.assertTrue(flag, AppErrors.ELEMENT_NOT_FOUND_ERROR);
    }
}
