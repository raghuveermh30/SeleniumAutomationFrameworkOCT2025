package com.qa.opencart.pages;

import com.qa.opencart.constants.AppConstants;
import com.qa.opencart.utils.ElementUtil;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private final WebDriver driver;
    private final ElementUtil elementUtil;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        elementUtil = new ElementUtil(driver);
    }


    //1. By Locators --> Page Locators --> Object Repository
    // Page Objects should not modify in other classes hence we need to achieve encapsulation
    private final By email = By.id("input-email");
    private final By password = By.id("input-password");
    private final By loginBtn = By.xpath("//input[@value='Login']");
    private final By forgotPwd = By.linkText("Forgotten Password");
    private final By registerLink = By.linkText("Register");

    //2. Public Page actions -- Methods (features)
    @Step("get Login Title")
    public String getLoginTitle() {
        String title = elementUtil.waitForTitleIs(AppConstants.LOGIN_PAGE_TITLE, AppConstants.DEFAULT_TIME_OUT);
        System.out.println("Title of Login Page : " + title);
        return title;
    }

    @Step("get Login Page Url")
    public String getLoginPageUrl() {
        String url = elementUtil.waitForUrlContains(AppConstants.LOGIN_PAGE_URL_FRACTION_VALUE, AppConstants.DEFAULT_TIME_OUT);
        System.out.println("Current of Login Page : " + url);
        return url;
    }

    @Step("is Forgot Pwd Link Exist")
    public boolean isForgotPwdLinkExist() {
        return elementUtil.doElementIsDisplayed(forgotPwd);
    }

    @Step("login with username : {0} and password : {1}")
    public HomePage doLogin(String uname, String pwd) {
        System.out.println("App credentials are " + uname + " : " + pwd);
        elementUtil.waitForElementVisible(email, AppConstants.SHORT_TIME_OUT).sendKeys(uname);
        elementUtil.doSendKeys(password, uname);
        elementUtil.doClick(loginBtn);
        return new HomePage(driver);
    }

    @Step("navigateToRegisterPage")
    public RegistrationPage navigateToRegisterPage() {
        elementUtil.doClick(registerLink);
        return new RegistrationPage(driver);
    }

}
