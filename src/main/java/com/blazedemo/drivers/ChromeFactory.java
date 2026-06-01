package com.blazedemo.drivers;

import com.blazedemo.utils.dataReader.PropertyReader;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

public class ChromeFactory extends AbstractDriver{
  private ChromeOptions getOptions() {
      ChromeOptions options = new ChromeOptions();
      options.addArguments("--start-maximized");              // Launch maximized
      options.addArguments("--disable-popup-blocking");       // Allow popups
      options.addArguments("--ignore-certificate-errors");    // Skip SSL errors
      options.addArguments("--incognito");                    // Private browsing
      options.addArguments("--disable-notifications");        // Block site notifications
      options.addArguments("--disable-extensions");           // Disable extensions


      if (PropertyReader.getProperty("ExecutionType").equalsIgnoreCase("LocalHeadless")
              ||
              PropertyReader.getProperty("ExecutionType").equalsIgnoreCase("Remote")
      ){
          options.addArguments("--headless");                     // Run headless (CI/CD)
  }

      options.addArguments("--disable-gpu");                  // Disable GPU (for headless stability)
      options.addArguments("--remote-debugging-port=9222");   // Enable remote debugging
      options.addArguments("--lang=en-US");                   // Set browser language
      options.setAcceptInsecureCerts(true);
      options.setPageLoadStrategy(PageLoadStrategy.EAGER);
      options.addArguments("--start-maximized");

      return options;
  }

    @Override
    public WebDriver createDriver() {
        if (PropertyReader.getProperty("ExecutionType").equalsIgnoreCase("Local")
                ||
                PropertyReader.getProperty("ExecutionType").equalsIgnoreCase("LocalHeadless")
        ) {
            ChromeOptions options = new ChromeOptions();
            return new ChromeDriver(options);
        }
        else if (PropertyReader.getProperty("executionType").equalsIgnoreCase("Remote")) {
            try {
                return new RemoteWebDriver(
                        new URI("http://" + PropertyReader.getProperty("remoteHost") + ":" + PropertyReader.getProperty("remotePort") + "/wd/hub").toURL(), getOptions()
                );
            } catch (MalformedURLException e) {
                throw new RuntimeException(e);
            } catch (URISyntaxException e) {
                throw new RuntimeException(e);
            }
        }
        else {
            return null;
        }

    }

}
