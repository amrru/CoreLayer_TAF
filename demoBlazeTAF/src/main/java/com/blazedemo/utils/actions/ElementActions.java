package com.blazedemo.utils.actions;

import com.blazedemo.utils.WaitManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.io.File;

public class ElementActions {
    private WebDriver driver;
    private WaitManager waitManager;

    public ElementActions(WebDriver driver){
        this.driver = driver;
        this.waitManager = new WaitManager(driver);
    }

    //clicking
    public void click(By locator){
        waitManager.fluentWait().until(d-> {

            try {
                WebElement element = d.findElement(locator);
                new Actions(d).scrollToElement(element);
                element.click();
                return true;
            }
            catch(Exception e){
                return false;
            }
        }
        );
    }
    //typing
    public void type(By locator, String text){
        waitManager.fluentWait().until(d-> {

                    try {
                        WebElement element = d.findElement(locator);
                        new Actions(d).scrollToElement(element);
                        element.sendKeys("text");
                        return true;
                    }
                    catch(Exception e){
                        return false;
                    }
                }
        );
    }
    //getting text
    public String getText(By locator){

        return waitManager.fluentWait().until(d-> {

                    try {
                        WebElement element = d.findElement(locator);
                        new Actions(d).scrollToElement(element);
                        return element.getText().isEmpty()? element.getText() : null;
                        
                    }
                    catch(Exception e){
                        return null;
                    }
                }
        );
    }

    public WebElement findElement(By locator){
        return driver.findElement(locator);
    }

    public void scrollToElement(By locator){
        WebElement element = driver.findElement(locator);
        // Scroll so that the element is brought into view without forcing it to the top
        ((JavascriptExecutor) driver).executeScript(
                "var rect = arguments[0].getBoundingClientRect();" +
                        "window.scrollBy(0, rect.top - (window.innerHeight/2));",
                element);
    }

    public void uploadFile(By locator, String filePath){
        String fileAbsolute = System.getProperty("user.dir") + File.separator + filePath;
        waitManager.fluentWait().until(d-> {

            try {
                WebElement element = d.findElement(locator);
                scrollToElement(locator);
                element.sendKeys(fileAbsolute);
                return true;
            }
            catch(Exception e){
                return null;
            }
        });
    }

}
