package com.expandtesting.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.expandtesting.driver.DriverManager;
import com.expandtesting.utils.ExtentReportManager;
import com.expandtesting.utils.ScreenshotUtil;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentTestListener implements ITestListener {
    private static final ExtentReports REPORT = ExtentReportManager.getReport();
    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        TEST.set(REPORT.createTest(result.getMethod().getMethodName())
                .assignCategory(result.getMethod().getGroups()));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        TEST.get().log(Status.PASS, result.getMethod().getDescription());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = TEST.get();
        test.fail(result.getThrowable());
        WebDriver driver = DriverManager.getDriver();
        if (driver != null) {
            String screenshotPath = ScreenshotUtil.capture(driver, result.getMethod().getMethodName());
            if (!screenshotPath.isBlank()) {
                test.addScreenCaptureFromPath("../" + screenshotPath.replace("\\", "/"));
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        TEST.get().skip(result.getThrowable());
    }

    @Override
    public void onFinish(ITestContext context) {
        REPORT.flush();
        TEST.remove();
    }
}
