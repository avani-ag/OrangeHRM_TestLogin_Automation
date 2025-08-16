package utils;

import com.aventstack.extentreports.Status;
import org.testng.*;

public class TestListener implements ITestListener,IConfigurationListener {

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();
        ExtentReportManager.createTest(testName, description != null ? description : "");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentReportManager.getTest().log(Status.PASS, "Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentReportManager.getTest().log(Status.FAIL,
                "Test Failed: " + result.getThrowable().getMessage());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentReportManager.getTest().log(Status.SKIP,
                "Test Skipped: " + result.getThrowable());
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentReportManager.flushReports();
    }
    @Override
    public void onConfigurationFailure(ITestResult itr) {
        String testName = itr.getMethod().getMethodName();
        ExtentReportManager.createTest(testName, "Configuration Failure");
        ExtentReportManager.getTest().log(Status.FAIL,
                "Config Failure: " + itr.getThrowable().getMessage());
    }
}
