package com.ecommerce.listeners;

import com.ecommerce.utils.Log;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {

    private int retryCount = 0;
    private int maxRetryCount = 2; // From config

    @Override
    public boolean retry(ITestResult result) {
        if (retryCount < maxRetryCount) {
            retryCount++;
            Log.warn("Retrying test: " + result.getName() + " - Attempt " + retryCount);
            return true;
        }
        return false;
    }
}