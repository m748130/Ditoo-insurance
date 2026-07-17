package utils;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.Status;

import utils.DriverFactory;

public class TestListener implements ITestListener {

   // @Override
    @Override
    public void onStart(ITestContext context) {
        System.out.println("=== Extent Report Started ===");
        ExtentManager.getInstance();
    }

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTestManager.setTest(
                ExtentManager.getInstance().createTest(result.getMethod().getMethodName()));
    }

   //	 @Override
    @Override
    public void onTestSuccess(ITestResult result) {

        ExtentTestManager.getTest().log(Status.PASS, "Test Passed");

        WebDriver driver = DriverFactory.getCurrentDriver();

        String screenshotPath =
                ScreenshotUtil.captureScreenshot(driver,
                        result.getMethod().getMethodName() + "_PASS");

        try {
            ExtentTestManager.getTest()
                    .addScreenCaptureFromPath(screenshotPath);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {

        ExtentTestManager.getTest().log(Status.FAIL, result.getThrowable());

        WebDriver driver = DriverFactory.getCurrentDriver();
        
        String screenshotPath =
                ScreenshotUtil.captureScreenshot(driver, result.getMethod().getMethodName() + "_FAIL");

        try {
            ExtentTestManager.getTest()
                    .addScreenCaptureFromPath(screenshotPath);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        ExtentTestManager.getTest().log(Status.SKIP, "Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("=== Flushing Extent Report ===");
        ExtentManager.getInstance().flush();
        ExtentTestManager.unload();
    }
}