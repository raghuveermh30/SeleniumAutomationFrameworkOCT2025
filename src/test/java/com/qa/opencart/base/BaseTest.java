package com.qa.opencart.base;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.aventstack.chaintest.service.ChainPluginService;
import com.qa.opencart.factory.DriverFactory;
import com.qa.opencart.pages.*;
import io.qameta.allure.Description;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.util.Properties;

//@Listeners(ChainTestListener.class)

public class BaseTest {

    WebDriver driver;
    DriverFactory driverFactory;
    protected Properties properties;
    protected LoginPage loginPage;
    protected HomePage homePage;
    protected ProductInfoPage productInfoPage;
    protected SearchResultsPage searchResultsPage;
    protected LogoutPage logoutPage;
    protected CommonsPage commonPage;
    protected RegistrationPage registrationPage;

    @Parameters({"browser"})
    @BeforeTest(alwaysRun = true, description = "Setup Method: Initialize the browser and navigate to the application URL")
    public void setup(String browserName) {
        driverFactory = new DriverFactory();
        properties = driverFactory.init_prop();
        if (browserName != null) {
            properties.setProperty("browser", browserName);
        }
        driver = driverFactory.initDriver(properties);
        //driver is now Thread Local driver
        loginPage = new LoginPage(driver);
        commonPage = new CommonsPage(driver);
        registrationPage = new RegistrationPage(driver);

//        ChainPluginService.getInstance().addSystemInfo("Build#", "1.0");
//        ChainPluginService.getInstance().addSystemInfo("Headless#", properties.getProperty("headless"));
//        ChainPluginService.getInstance().addSystemInfo("Incognito#", properties.getProperty("incognito"));
//        ChainPluginService.getInstance().addSystemInfo("Author#", "Naveen Automation Labs");
    }

    @AfterMethod
    public void attachScreenshotOnFailure(ITestResult result) {
        if (!result.isSuccess()) {
            ChainTestListener.embed(DriverFactory.getScreenshotFile(), "image/png");
            // ChainTestListener.embed(DriverFactory.getScreenshotByte(), "image/png");
            //ChainTestListener.embed(DriverFactory.getScreenshotBase64(), "image/png");
        }
    }

    @AfterTest(alwaysRun = true, description = "Teardown Method: Close the browser and clean up resources")
    public void tearDown() {
        driver.quit();
    }
}
