package com.blazedemo.drivers;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class FireFoxFactory extends AbstractDriver{
    private FirefoxOptions getOptions(){
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--start-maximized");              // Launch maximized
        options.addArguments("--disable-popup-blocking");       // Allow popups
        options.addArguments("--ignore-certificate-errors");    // Skip SSL errors
        options.addArguments("--incognito");                    // Private browsing
        options.addArguments("--disable-notifications");        // Block site notifications
        options.addArguments("--disable-extensions");           // Disable extensions
        options.addArguments("--headless");                     // Run headless (CI/CD)
        options.addArguments("--disable-gpu");                  // Disable GPU (for headless stability)
        options.addArguments("--remote-debugging-port=9222");   // Enable remote debugging
        options.addArguments("--lang=en-US");                   // Set browser language
        options.setAcceptInsecureCerts(true);
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        options.addArguments("--start-maximized");

        return options;
    }

    @Override
    public WebDriver createDriver(){
        return new FirefoxDriver(getOptions());
    }
}
