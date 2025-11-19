package id.anteraja.selenium.page;

import id.anteraja.selenium.base.BaseTest;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class LandingPage {
    private WebDriver driver;

    @FindBy(className = "post-title") private WebElement textLoginSuccess;

    @FindBy(xpath = "//strong[text()='Congratulations student. You successfully logged in!']") private WebElement textCongrats;

    @FindBy(xpath = "//a[text()='Log out']") private WebElement logoutBtn;

    @FindBy(css = "div[id='error']") private WebElement errorNotification;

    //
    public LandingPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @Step("Verify text Login Success is displayed as {0}")
    public void verifyText(String expectedText) {
        Assert.assertEquals(textLoginSuccess.getText(), expectedText);
        Assert.assertTrue(textCongrats.isDisplayed());
    }

    @Step("Verify login url {0} is correct")
    public void verifyUrl(String expectedUrl){
        String actualUrl = driver.getCurrentUrl();
        Assert.assertTrue(actualUrl.contains(expectedUrl), "Login URL is correct");
    }

    @Step("Verify Logout button is displayed in Landing page")
    public void verifyLogoutBtn(){
        Assert.assertTrue(logoutBtn.isDisplayed(), "Logout Button is exist");
    }

    @Step("Verify error notification is displayed for invalid login")
    public void verifyErrorNotification(){
        Assert.assertTrue(errorNotification.isDisplayed(), "Error Notification is displayed");
    }

    @Step("Verify error message is displayed for invalid login")
    public void verifyErrorMessage(String expectedMessage){
        Assert.assertEquals(errorNotification.getText(), expectedMessage);
    }
}
