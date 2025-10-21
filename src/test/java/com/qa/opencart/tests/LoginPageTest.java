package com.qa.opencart.tests;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.AppConstants;
import com.qa.opencart.constants.AppErrors;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Epic("SUP-12345 - Login Page Design for OpenCart Application")
@Story("SUP-100 - Login Page Features for OpenCart Application")
@Feature("SUP-1 - Login Page Test Features")
public class LoginPageTest extends BaseTest {

    @Description("Login Page Title Test")
    @Severity(SeverityLevel.MINOR)
    @Owner("Raghuveer Hanumantharaya")
    @Test
    public void loginPageTitleTest() {
        ChainTestListener.log("Verify Login Page Title Test");
        String loginPageTitle = loginPage.getLoginTitle();
        Assert.assertEquals(loginPageTitle, AppConstants.LOGIN_PAGE_TITLE, AppErrors.TITLE_MISMATCH_ERROR);
        ChainTestListener.log("Login Page Title is: " + loginPageTitle);
    }

    @Description("Login Page URL Test")
    @Severity(SeverityLevel.TRIVIAL)
    @Owner("Raghuveer Hanumantharaya")
    @Test
    public void loginPageUrlTest() {
        ChainTestListener.log("Verify Login Page URL Test");
        String loginPageUrl = loginPage.getLoginPageUrl();
        Assert.assertTrue(loginPageUrl.contains(AppConstants.LOGIN_PAGE_URL_FRACTION_VALUE));
        ChainTestListener.log("Login Page URL is: " + loginPageUrl);
    }

    @Description("Forgot Password Link Test")
    @Severity(SeverityLevel.NORMAL)
    @Owner("Naveen Automation Labs")
    @Test
    public void forgotPassLinkExist() {
        ChainTestListener.log("Verify Forgot Password Link Test");
        boolean flag = loginPage.isForgotPwdLinkExist();
        Assert.assertTrue(flag, AppErrors.FORGOT_PASS_NOT_FOUND_ERROR);
    }

    @Description("Login Test with valid credentials")
    @Owner("Naveen Automation Labs")
    @Test(priority = Integer.MAX_VALUE)
    public void loginTest() {
        ChainTestListener.log("Login to Application");
        homePage = loginPage.doLogin(properties.getProperty("username"), properties.getProperty("password"));
        Assert.assertEquals(homePage.getHomePageTitle(), AppConstants.HOME_PAGE_TITLE, AppErrors.TITLE_MISMATCH_ERROR);
    }

    @Description("Logo Displayed Test on Home Page")
    @Test
    public void logoDisplayedTest() {
        ChainTestListener.log("Verify Logo on Home Page Test");
        Assert.assertTrue(commonPage.isLogoDisplayed(), AppErrors.LOGO_NOT_FOUND_ERROR);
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
    @Test(dataProvider = "getFooterData", description = "Checking Important Footer Links on Home Page", enabled = true)
    public void checkFooterLinkTest(String footerValue) {
        ChainTestListener.log("Checking Footer Link: " + footerValue);
        boolean flag = commonPage.checkFooterLink(footerValue);
        Assert.assertTrue(flag, AppErrors.ELEMENT_NOT_FOUND_ERROR);
    }
}

