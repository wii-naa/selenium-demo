package id.anteraja.selenium.page;

import id.anteraja.selenium.utils.CustomActions;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    private final WebDriver driver;
    CustomActions customActions = new CustomActions();

    @FindBy(id = "username") private WebElement userName;

    @FindBy(id = "password") private WebElement password;

    @FindBy(id = "submit") private WebElement submitButton;


    public LoginPage(WebDriver driver) {
        this.driver = driver;
        //harus pake ini untuk ngebaca findby
        PageFactory.initElements(driver, this);
    }

    @Step("Input Username")
    public void setUserName(String username) {
        customActions.waitAndInputValue(userName, username);
    }

    @Step("Input Password")
    public void setPassword(String pass) {
        customActions.waitAndInputValue(password, pass);
    }

    @Step("Click the Login button")
    public void clickSubmitButton() {
        customActions.waitAndClick(submitButton);
    }
}
