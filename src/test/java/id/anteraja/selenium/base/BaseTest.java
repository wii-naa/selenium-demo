package id.anteraja.selenium.base;

import id.anteraja.selenium.utils.ConfigReader;
import io.qameta.allure.Step;
import jdk.jfr.Description;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


public class BaseTest {
    /*
    //browser jalan serial & sequence
    protected static WebDriver driver;*/

    //browser jalan parallel
    protected static ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    @Step("Open URL with selected browser")
    @BeforeMethod
    public void setUP() {
        String browser = System.getProperty("browser", "chrome");
        initializeBroswer(browser);

        WebDriver driver = getDriver();
        if (driver != null) {
            driver.manage().window().maximize();
            driver.get(ConfigReader.loadAppConfig().getProperty("practice.automation.com"));
        } else {
            System.out.println("Driver is null");
        }

    }

    private void initializeBroswer(String browser) {
        WebDriver driver = null;
        /*Run the automation test on two browsers allowes*/
        switch (browser.toLowerCase()) {
            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--incognito");
                driver = new ChromeDriver(chromeOptions);
                break;

            case "firefox":
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                firefoxOptions.addArguments("--incognito");
                driver = new FirefoxDriver(firefoxOptions);
                break;

            default:
                chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--incognito");
                driver = new ChromeDriver(chromeOptions);
                break;

        }
        driverThreadLocal.set(driver);
    }

    public WebDriver getDriver(){
        WebDriver driver = driverThreadLocal.get();
        return driver;
    }

    /*@Step("Automation test done, close the browser")
    @AfterMethod
    public void quit() {
        WebDriver driver = driverThreadLocal.get();
        if (driver != null) {
            driver.quit();
        }
        driverThreadLocal.remove();
    }*/
}
