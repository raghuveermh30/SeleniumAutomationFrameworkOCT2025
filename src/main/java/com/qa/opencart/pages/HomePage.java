package com.qa.opencart.pages;

import com.qa.opencart.constants.AppConstants;
import com.qa.opencart.utils.ElementUtil;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class HomePage {

    private final WebDriver driver;
    private final ElementUtil elementUtil;


    public HomePage(WebDriver driver) {
        this.driver = driver;
        elementUtil = new ElementUtil(driver);
    }

    //1. By Locators --> Object Repo
    private final By logoutLink = By.linkText("Logout");
    private final By headers = By.cssSelector("div#content > h2");
    private final By search = By.name("search");
    private final By searchBtn = By.cssSelector("div#search button");

    //2. Page Actions
    @Step("get Home Page Title")
    public String getHomePageTitle() {
        return elementUtil.waitForTitleIs(AppConstants.HOME_PAGE_TITLE, AppConstants.DEFAULT_TIME_OUT);
    }

    @Step("get Home Page Url")
    public String getHomePageUrl() {
        String url = elementUtil.waitForUrlContains(AppConstants.HOME_PAGE_URL_FRACTION_VALUE, AppConstants.DEFAULT_TIME_OUT);
        System.out.println("Home Page Title --> " + url);
        return url;
    }

    @Step("isLogoutLinkExist")
    public boolean isLogoutLinkExist() {
        return elementUtil.doElementIsDisplayed(logoutLink);

    }

    @Step("getHeaders")
    public List<String> getHeaders() {
        List<WebElement> headersList = elementUtil.waitForElementsToBePresent(headers, AppConstants.SHORT_TIME_OUT);
        List<String> headersValueList = new ArrayList<>();
        for (WebElement header : headersList) {
            String text = header.getText();
            headersValueList.add(text);
        }
        return headersValueList;
    }

    @Step("doSearch with product key : {0}")
    public SearchResultsPage doSearch(String searchKey) {
        System.out.println("Search Key is : " + searchKey);
        WebElement element = elementUtil.waitForElementVisible(search, AppConstants.MEDIUM_TIME_OUT);
        elementUtil.doSendKeys(element, searchKey);
        elementUtil.doClick(searchBtn);
        return new SearchResultsPage(driver);
    }

    @Step("click Logout")
    public void clickLogout() {
        if (isLogoutLinkExist()) {
            elementUtil.doClick(logoutLink);
        }
    }

}
