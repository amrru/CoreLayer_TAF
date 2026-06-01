package com.blazedemo.validations;

import com.blazedemo.utils.logsManager.logManager;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.asserts.Assertion;
import org.testng.asserts.SoftAssert;

public class validation extends BaseAssertion{
    private static SoftAssert softAssert = new SoftAssert();
    static boolean used = false;

    protected validation(WebDriver driver){
        super(driver);

    }
    @Override
    protected void assertTrue(boolean condition, String message) {
        used = true;
        softAssert.assertTrue(condition, message);
    }

    @Override
    protected void assertFalse(boolean condition, String message) {
        used = true;
        softAssert.assertFalse(condition, message);
    }

    @Override
    protected void assertEquals(String actual, String expected, String message) {
        used = true;
        softAssert.assertEquals(actual,expected, message);
    }
    protected static void assertAll() {
        if(!used) return;

        try{
            softAssert.assertAll();
        }
        catch(AssertionError e){
            logManager.error("Assertion failed : ", e.getMessage());
        }
        finally {
            softAssert = new SoftAssert();
        }

    }

}
