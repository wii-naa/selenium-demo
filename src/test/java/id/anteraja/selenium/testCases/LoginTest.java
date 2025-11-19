package id.anteraja.selenium.testCases;

import id.anteraja.selenium.base.BaseTest;
import id.anteraja.selenium.page.ExceptionPage;
import id.anteraja.selenium.page.LandingPage;
import id.anteraja.selenium.page.LoginPage;
import id.anteraja.selenium.utils.ConfigReader;
import id.anteraja.selenium.utils.RetryAnalyzer;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    String validUser = ConfigReader.loadAppConfig().getProperty("valid.user");
    String validPassword = ConfigReader.loadAppConfig().getProperty("valid.pass");
    String invalidUser = ConfigReader.loadAppConfig().getProperty("invalid.user");
    String invalidPass = ConfigReader.loadAppConfig().getProperty("invalid.pass");

    @Description("Test Valid Login")
    @Test
    public void validLogin(){
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.setUserName(validUser);
        loginPage.setPassword(validPassword);
        loginPage.clickSubmitButton();

        LandingPage landingPage = new LandingPage(getDriver());
        landingPage.verifyText("Logged In Successfully");
        landingPage.verifyUrl("/logged-in-successfully/");
        landingPage.verifyLogoutBtn();
    }

    @Description("Test Login with invalid username")
    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void invalidUsername(){
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.setUserName(invalidUser);
        loginPage.setPassword(validPassword);
        loginPage.clickSubmitButton();

        LandingPage landingPage = new LandingPage(getDriver());
        landingPage.verifyErrorNotification();
        landingPage.verifyErrorMessage("<Your username is invalid!ddddd");
    }

    @Description("Test Login with invalid password")
    @Test
    public void invalidPassword(){
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.setUserName(validUser);
        loginPage.setPassword(invalidPass);
        loginPage.clickSubmitButton();

        LandingPage landingPage = new LandingPage(getDriver());
        landingPage.verifyErrorNotification();
        landingPage.verifyErrorMessage("Your password is invalid!");
    }

}
