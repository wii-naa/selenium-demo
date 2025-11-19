package id.anteraja.selenium.page;

import id.anteraja.selenium.utils.CustomActions;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.util.List;

public class ExceptionPage {
    private WebDriver driver;
    CustomActions customActions = new CustomActions();

    @FindBy(css = "a[href='https://practicetestautomation.com/practice/']") private WebElement practiceTab;
    @FindBy(css = "a[href='https://practicetestautomation.com/practice-test-exceptions/']") private WebElement pageTestExceptions;
    @FindBy(css = "button[id='add_btn']") private WebElement addButton;
    @FindBy(css = "div[id='row2']") private WebElement row2inputField;
    @FindBy(className = "input-field") private List<WebElement> inputField;
    @FindBy(id = "save_btn") private List<WebElement> saveButton;
    @FindBy(xpath = "//div[text()='Row 2 was saved']") private WebElement textSaved;

    public ExceptionPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    @Step("select Practice tab to open the practice page")
    public void clickPracticeTab(){
        practiceTab.click();
    }

    @Step("select Test Exceptions to see the selenium exception test cases")
    public void clickTestExceptions(){
        pageTestExceptions.click();
    }

    @Step("verify destination page is open")
    public void verifyURL(String expectedURL){
        String actualURL = driver.getCurrentUrl();
        Assert.assertTrue(actualURL.contains(expectedURL), "the URL is correct");
    }

    @Step("click add button")
    public void clickAddButton(){
        customActions.waitAndClick(addButton);
    }

    @Step("verify row 2 input field is displayed")
    public void verifyField(){
        customActions.waitAndVerifyElementDisplayed(row2inputField);
    }

    @Step("input text in row 2")
    public void inputFavFood(String value){
        customActions.waitAndInputValue(inputField.get(1), value);
    }

    @Step("click name Save button")
    public void clickSaveButton(){
        customActions.waitAndClick(saveButton.get(1));
    }

    @Step("varify Row 2 has been saved")
    public void verifyText(){
        customActions.waitAndVerifyElementDisplayed(textSaved);
    }


}
