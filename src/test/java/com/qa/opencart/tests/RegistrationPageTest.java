package com.qa.opencart.tests;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.AppConstants;
import com.qa.opencart.pages.RegistrationPage;
import com.qa.opencart.utils.ExcelUtil;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

@Epic("SUP-12347 - Registration Page Design for OpenCart Application")
@Story("SUP-102 - Registration Page Features for OpenCart Application")
@Feature("SUP-3 - Registration Page Test Features")
public class RegistrationPageTest extends BaseTest {


    @DataProvider
    public Object[][] getRegistrationData() {
        return ExcelUtil.getTestData(AppConstants.REGISTRATION_SHEET_NAME);
    }

    @Description("User Registration Test")
    @Severity(SeverityLevel.CRITICAL)
    @Test(dataProvider = "getRegistrationData")
    public void userRegistrationTest(String firstName, String lastName, String email, String telephone, String password, String confirmPassword) {
        RegistrationPage registrationPage = loginPage.navigateToRegisterPage();
        registrationPage.doRegister(firstName, lastName, email, telephone, password, confirmPassword);
        Assert.assertTrue(registrationPage.isRegistrationSuccessMessageExist());
        logoutPage = registrationPage.clickOnLogoutLink();
        Assert.assertTrue(logoutPage.accountLogoutDisplayed());
        logoutPage.clickOnRegisterLink();
    }

}
