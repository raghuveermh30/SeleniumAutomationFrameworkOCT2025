package com.qa.opencart.pages;

import com.qa.opencart.utils.ElementUtil;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage {

    private WebDriver driver;
    private ElementUtil elementUtil;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        elementUtil = new ElementUtil(driver);
    }

    // Locators
    private final By firstName = By.id("input-firstname");
    private final By lastName = By.id("input-lastname");
    private final By email = By.id("input-email");
    private final By telephone = By.id("input-telephone");
    private final By password = By.id("input-password");
    private final By confirmPassword = By.id("input-confirm");
    private final By checkBox = By.name("agree");
    private final By continueBtn = By.xpath("//input[@value='Continue']");
    private final By successMsg = By.cssSelector("div#content h1");
    private final By logoutLink = By.linkText("Logout");


    // Methods
    @Step("user registration with details: {0}, {1}, {2}, {3}, {4}, {5}")
    public String doRegister(String fName, String lName, String emailId, String phone, String pwd, String confPwd) {
        elementUtil.waitForElementVisible(firstName, 10);
        elementUtil.doSendKeys(firstName, fName);
        elementUtil.doSendKeys(lastName, lName);
        emailId = String.valueOf(System.currentTimeMillis()).substring(7) + emailId;
        elementUtil.doSendKeys(email, emailId);
        elementUtil.doSendKeys(telephone, phone);
        elementUtil.doSendKeys(password, pwd);
        elementUtil.doSendKeys(confirmPassword, confPwd);
        elementUtil.doClick(checkBox);
        elementUtil.doClick(continueBtn);
        return elementUtil.doElementGetText(successMsg);
    }

    @Step("check if registration success message exists")
    public boolean isRegistrationSuccessMessageExist() {
        elementUtil.waitForElementVisible(successMsg, 10);
        return elementUtil.doElementIsDisplayed(successMsg);
    }

    @Step("click on logout link")
    public LogoutPage clickOnLogoutLink() {
        elementUtil.waitForElementVisible(logoutLink, 10);
        elementUtil.doClick(logoutLink);
        return new LogoutPage(driver);
    }

}