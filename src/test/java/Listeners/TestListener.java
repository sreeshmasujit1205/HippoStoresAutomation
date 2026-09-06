package Listeners;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import base.BaseClass;
import utilities.ExtentReportManager;
import utilities.ScreenshotUtils;

public class TestListener implements ITestListener {

    // Get the Extent Report object
    ExtentReports extent =
            ExtentReportManager.getExtentReport();

    // Represents the test currently running
    ExtentTest test;

    @Override
    public void onStart(ITestContext context) {

        System.out.println(
                "Suite/Test Started: " + context.getName()
        );
    }

    @Override
    public void onTestStart(ITestResult result) {

        // Create the test inside the Extent Report
        test = extent.createTest(result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {

    	System.out.println(
                "Test Passed: " + result.getName()
        );

        test.pass("Test Passed");

        // Get the test class object
        Object testClass = result.getInstance();

        // Convert it to BaseClass
        BaseClass baseClass = (BaseClass) testClass;

        // Get the driver
        WebDriver driver = baseClass.getDriver();

        // Capture screenshot
        String screenshotPath =
                ScreenshotUtils.captureScreenshot(
                        driver,
                        result.getName() + "_Passed"
                );

        // Attach screenshot to Extent Report
        try {

        	test.addScreenCaptureFromPath("../" + screenshotPath);
        	
        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {

        System.out.println(
                "Test Failed: " + result.getName()
        );

        // Add failure and exception to the report
        test.fail(result.getThrowable());

        Object testClass = result.getInstance();

        BaseClass baseClass = (BaseClass) testClass;

        WebDriver driver = baseClass.getDriver();

        String screenshotPath =
                ScreenshotUtils.captureScreenshot(
                        driver,
                        result.getName()
                );

        // Add the failure screenshot to the report
        try {

        	test.addScreenCaptureFromPath("../" + screenshotPath);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        System.out.println(
                "Test Skipped: " + result.getName()
        );

        // Mark the test as skipped in the report
        test.skip("Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {

        System.out.println(
                "Suite/Test Finished: " + context.getName()
        );

        // Create and save the final HTML report
        extent.flush();
    }
}