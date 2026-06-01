package com.blazedemo.utils.actions;

import com.blazedemo.utils.WaitManager;
import com.blazedemo.utils.logsManager.logManager;
import org.openqa.selenium.WebDriver;

public class AlertsActions {
    private final WebDriver driver;
    private final WaitManager waitManager;

    public AlertsActions(WebDriver driver){
        this.driver = driver;
        this.waitManager = new WaitManager(driver);
    }

    public void acceptAlert(){
        waitManager.fluentWait().until(d ->{
                try{
                    d.switchTo().alert().accept();
                    return true;

        }
                catch(Exception e){
                    logManager.error("Failed to accept alert " + e.getMessage());
                    return false;
                }
        });
    }

    public void dismissAlert(){
        waitManager.fluentWait().until(d ->{
            try{
                d.switchTo().alert().dismiss();
                return true;

            }
            catch(Exception e){
                logManager.error("Failed to dismiss alert " + e.getMessage());
                return false;
            }
        });
    }

    public String getAlertText(){
        waitManager.fluentWait().until(d ->{
            try{
                String text = d.switchTo().alert().getText();
                return !text.isEmpty() ? text : null;

            }
            catch(Exception e){
                logManager.error("Failed to get message from alert " + e.getMessage());
                return false;
            }
        });
        return "";
    }

    public void sendAlertText(String text){
        waitManager.fluentWait().until(d ->{
            try{
                 d.switchTo().alert().sendKeys(text);
                 return true;
            }
            catch(Exception e){
                logManager.error("Failed to send text to alert " + e.getMessage());
                return false;
            }
        });
        }


}
