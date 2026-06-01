package com.blazedemo.utils.actions;

import com.blazedemo.utils.logsManager.logManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;

public class BrowsersActions {
    private final WebDriver driver;
    public BrowsersActions(WebDriver driver){
        this.driver = driver;
    }
    public void maximize() {
        driver.manage().window().maximize();
    }

    public void minimize() {
        driver.manage().window().minimize();
    }

    public void fullscreen() {
        driver.manage().window().fullscreen();
    }

    public String getCurrenturl(){
        String url = driver.getCurrentUrl();
        logManager.info("Current url : "+ url);
        return url;
    }

    public void navigate(String url){
        logManager.info("Navigate to  : "+ url);
        driver.get(url);
    }

    public void refreshPage(){
        driver.navigate().refresh();
    }

    public void closeCurrentWindow(){
        driver.close();
    }

    public void openNewWindow(){
        driver.switchTo().newWindow(WindowType.WINDOW);
    }

}
