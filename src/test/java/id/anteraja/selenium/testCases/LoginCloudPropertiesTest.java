package id.anteraja.selenium.testCases;

import id.anteraja.selenium.base.BaseTest;
import id.anteraja.selenium.page.ExceptionPage;
import id.anteraja.selenium.page.LandingPage;
import id.anteraja.selenium.page.LoginPage;
import id.anteraja.selenium.utils.CloudProperties;
import id.anteraja.selenium.properties.JsonParser;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

@Feature("Functional login test using hit API to get credentials")
public class LoginCloudPropertiesTest extends BaseTest {

    JsonParser parser = new JsonParser();
    CloudProperties cloudProperties = new CloudProperties(parser);
    String validUser = cloudProperties.validUser();
    String validPass = cloudProperties.validPass();
    String invalidUser = cloudProperties.invalidUser();
    String invalidPass = cloudProperties.invalidPass();

    @Description("Login with valid credentials from response API")
    @Test(enabled = false)
    public void validLogin(){
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.setUserName(validUser);
        loginPage.setPassword(validPass);
        loginPage.clickSubmitButton();

        LandingPage landingPage = new LandingPage(getDriver());
        landingPage.verifyText("Logged In Successfully");
        landingPage.verifyUrl("/logged-in-successfully/");
        landingPage.verifyLogoutBtn();
    }

    @Description("Test Login with invalid username")
    @Test(enabled = false)
    public void invalidUsername(){
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.setUserName(invalidUser);
        loginPage.setPassword(validPass);
        loginPage.clickSubmitButton();

        LandingPage landingPage = new LandingPage(getDriver());
        landingPage.verifyErrorNotification();
        landingPage.verifyErrorMessage("Your username is invalid!");
    }

    @Description("Test Login with invalid password")
    @Test(enabled = false)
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
