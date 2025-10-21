package com.qa.opencart.factory;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.Properties;

public class OptionsManager {

    private Properties properties;
    private ChromeOptions chromeOptions;
    private FirefoxOptions firefoxOptions;
    private EdgeOptions edgeOptions;

    public OptionsManager (Properties properties) {
        this.properties = properties;
    }

    public ChromeOptions getChromeOptions(){
        chromeOptions = new ChromeOptions();
        if(Boolean.parseBoolean(properties.getProperty("headless"))) {
            System.out.println("===Running in Headless Mode===");
            chromeOptions.addArguments("--headless");
        }
        if(Boolean.parseBoolean(properties.getProperty("incognito"))) {
            System.out.println("===Running in Incognito Mode===");
            chromeOptions.addArguments("--incognito");
        }
        return chromeOptions;
    }

    public FirefoxOptions getFirefoxOptions(){
        firefoxOptions = new FirefoxOptions();
        if(Boolean.parseBoolean(properties.getProperty("headless"))) {
            System.out.println("===Running in Headless Mode===");
            firefoxOptions.addArguments("--headless");
        }
        if(Boolean.parseBoolean(properties.getProperty("incognito"))) {
            System.out.println("===Running in Incognito Mode===");
            firefoxOptions.addArguments("--incognito");
        }
        return firefoxOptions;
    }

    public EdgeOptions getEdgeOptions(){
        edgeOptions = new EdgeOptions();
        if(Boolean.parseBoolean(properties.getProperty("headless"))) {
            System.out.println("===Running in Headless Mode===");
            edgeOptions.addArguments("--headless");
        }
        if(Boolean.parseBoolean(properties.getProperty("incognito"))) {
            System.out.println("===Running in Incognito Mode===");
            edgeOptions.addArguments("--inPrivate");
        }
        return edgeOptions;
    }
}
