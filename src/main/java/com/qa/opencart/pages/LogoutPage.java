package com.qa.opencart.pages;

import com.qa.opencart.utils.ElementUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LogoutPage {

    private final WebDriver driver;
    private ElementUtil elementUtil;

    public LogoutPage(WebDriver driver) {
        this.driver = driver;
        elementUtil = new ElementUtil(driver);
    }

    //1. By Locators
    private final By accountLogout = By.xpath("//h1[text()='Account Logout']");
    private final By loginBtn = By.linkText("Login");
    private final By registerLink = By.linkText("Register");

    public String getLogoutPageTitle() {
        String title = driver.getTitle();
        System.out.println("Home Page Title --> " + title);
        return title;
    }

    public String getLogoutPageUrl() {
        String url = driver.getCurrentUrl();
        System.out.println("Home Page Title --> " + url);
        return url;
    }

    public boolean accountLogoutDisplayed() {
        elementUtil.waitForElementVisible(accountLogout, 10);
        return driver.findElement(accountLogout).isDisplayed();
    }

    public boolean loginBtnDisplayed() {
        return driver.findElement(loginBtn).isDisplayed();
    }

    public RegistrationPage clickOnRegisterLink() {
        elementUtil.waitForElementVisible(registerLink, 10);
        elementUtil.doClick(registerLink);
        return new RegistrationPage(driver);
    }
}
