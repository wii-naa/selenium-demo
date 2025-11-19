package id.anteraja.selenium.utils;

import id.anteraja.selenium.base.BaseTest;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class CustomActions {
    private final BaseTest baseTest = new BaseTest();
    private final String timeout = ConfigReader.loadAppConfig().getProperty("time.out");
    private final WebDriverWait wait = new WebDriverWait(baseTest.getDriver(), Duration.ofSeconds(Integer.parseInt(timeout)));

    public void waitElementClickable(WebElement element){
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public void waitElementVisible(WebElement element){
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void waitAndClick(WebElement element){
        waitElementClickable(element);
        element.click();
    }

    public void waitAndInputValue(WebElement element, String value){
        waitElementVisible(element);
        element.sendKeys(value);
    }

    public void waitAndVerifyElementDisplayed(WebElement element){
        waitElementVisible(element);
        Assert.assertTrue(element.isDisplayed());
    }

}
