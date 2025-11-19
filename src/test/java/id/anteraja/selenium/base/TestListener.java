package id.anteraja.selenium.base;

import id.anteraja.selenium.utils.Screenshots;
import io.qameta.allure.Allure;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    Screenshots screenshots = new Screenshots();
    @Override
    public void onTestStart(ITestResult result){
        Allure.step("Starting test: "+result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result){
        Allure.step("Test Passed: "+result.getName());

        try {
            String screenshotName = result.getMethod().getMethodName();
            screenshots.takeScreenshot(screenshotName);
            screenshots.attachScreenshotPNG(screenshotName);
        } catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void onTestFailure(ITestResult result){
        Allure.step("Test Failed: "+result.getName());

        try {
            String screenshotName = result.getMethod().getMethodName();
            screenshots.takeScreenshot(screenshotName);
            screenshots.attachScreenshotPNG(screenshotName);
        } catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result){
        Allure.step("Test Skipped: "+result.getName());
    }

    @Override
    public void onStart(ITestContext context){
        Allure.step("Starting test suite: "+context.getName());
    }

    @Override
    public void onFinish(ITestContext context){
        Allure.step("Test suite finished "+context.getName());
    }
}