package com.api.base;

import com.api.utils.ExtentReportManager;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;

import java.lang.reflect.Method;

public class BaseTest {

    @BeforeMethod
    public void setupTest(Method method) {
        ExtentReportManager.createTest(method.getName());
    }

    @AfterMethod
    public void checkStatus(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            ExtentReportManager.getTest().fail(result.getThrowable());
            ExtentReportManager.getTest().fail("Test Case Failed");
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            ExtentReportManager.getTest().pass("Test Case Passed");
        } else if (result.getStatus() == ITestResult.SKIP) {
            ExtentReportManager.getTest().skip("Test Case Skipped");
        }
    }

    @AfterSuite
    public void tearDownSuite() {
        ExtentReportManager.flushReport();
    }
}
