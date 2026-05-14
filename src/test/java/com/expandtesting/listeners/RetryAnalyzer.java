package com.expandtesting.listeners;

import com.expandtesting.config.ConfigReader;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {
    private int attempt;

    @Override
    public boolean retry(ITestResult result) {
        if (attempt < ConfigReader.getRetryCount()) {
            attempt++;
            return true;
        }
        return false;
    }
}
