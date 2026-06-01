package com.blazedemo.utils.actions;

import com.blazedemo.utils.WaitManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class frameActions {
    private final WebDriver driver;
    private final WaitManager waitManager;
    public frameActions(WebDriver driver){
        this.driver= driver;
        this.waitManager = new WaitManager(driver);
    }

    public void switchToFrame(int index){
        waitManager.fluentWait().until(
                d -> {
                    try {
                        d.switchTo().frame(index);
                        return true;
                    }
                    catch(Exception e){
                        return false;
                    }
                }
        );
    }

    public void switchToFrameByNameOrid(int id){
        waitManager.fluentWait().until(
                d -> {
                    try {
                        d.switchTo().frame(id);
                        return true;
                    }
                    catch(Exception e){
                        return false;
                    }
                }
        );
    }


    public void switchToFrameByWebElement(By locator){
        waitManager.fluentWait().until(
                d -> {
                    try {
                        d.switchTo().frame(d.findElement(locator));
                        return true;
                    }
                    catch(Exception e){
                        return false;
                    }
                }
        );
    }





}
