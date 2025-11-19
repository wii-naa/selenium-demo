package id.anteraja.selenium.testCases;

import id.anteraja.selenium.base.BaseTest;
import id.anteraja.selenium.page.ExceptionPage;
import id.anteraja.selenium.page.LandingPage;
import id.anteraja.selenium.page.LoginPage;
import id.anteraja.selenium.utils.ConfigReader;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

public class ExceptionTest extends BaseTest {
    String validUser = ConfigReader.loadAppConfig().getProperty("valid.user");
    String validPassword = ConfigReader.loadAppConfig().getProperty("valid.pass");
    Long timeout = Long.valueOf(ConfigReader.loadAppConfig().getProperty("time.out"));

    @Description("Test Exception for verify Row 2")
    @Test
    public void verifyRow2(){
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.setUserName(validUser);
        loginPage.setPassword(validPassword);
        loginPage.clickSubmitButton();

        ExceptionPage exceptionPage = new ExceptionPage(getDriver());
        exceptionPage.clickPracticeTab();
        exceptionPage.verifyURL("/practice/");
        exceptionPage.clickTestExceptions();
        exceptionPage.verifyURL("/practice-test-exceptions/");
        exceptionPage.clickAddButton();
        exceptionPage.verifyField();
        exceptionPage.inputFavFood("Satay");
        exceptionPage.clickSaveButton();
        exceptionPage.verifyText();
    }
}
