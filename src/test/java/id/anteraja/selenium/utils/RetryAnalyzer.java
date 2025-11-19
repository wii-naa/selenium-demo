package id.anteraja.selenium.utils;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {
    private int count = 0;
    private final int maxRetryCount = Integer.parseInt(ConfigReader.loadAppConfig().getProperty("maximum.retries"));


    @Override
    public boolean retry(ITestResult iTestResult) {
        if (count < maxRetryCount) {
            count++;
            return true;
        }
        return false;
    }
}
