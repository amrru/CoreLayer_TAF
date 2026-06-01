package com.blazedemo.Media;

import org.openqa.selenium.*;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class ScreenShotsManager {

    // Full page screenshot
    private void takeFullPageScreenshot(WebDriver driver, String testName) {
        try {
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.move(
                    Path.of(screenshot.getAbsolutePath()),
                    Path.of("resources/screenshots/" + testName + "_fullpage.png")
            );
        } catch (IOException e) {
            throw new RuntimeException("Failed to take full page screenshot", e);
        }
    }

    // Element-specific screenshot using By locator
    private void takeElementScreenshot(WebDriver driver, By locator, String screenshotName) {
        try {
            WebElement element = driver.findElement(locator);
            File screenshot = element.getScreenshotAs(OutputType.FILE);
            Files.move(
                    Path.of(screenshot.getAbsolutePath()),
                    Path.of("resources/screenshots/" + screenshotName + "_element.png")
            );
        } catch (IOException e) {
            throw new RuntimeException("Failed to take element screenshot for locator: " + locator, e);
        }
    }
}

