package utils;

import java.io.File;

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
            System.out.println("Screenshot Path : " + screenshotPath);
            System.out.println("File Exists : " + new File(screenshotPath).exists());

            ExtentTestManager.getTest().pass(
            	    "Screenshot",
            	    com.aventstack.extentreports.MediaEntityBuilder
            	        .createScreenCaptureFromPath(screenshotPath)
            	        .build()
            	);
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
            System.out.println("Screenshot Path : " + screenshotPath);
            System.out.println("File Exists : " + new File(screenshotPath).exists());

            ExtentTestManager.getTest()
                    .addScreenCaptureFromPath(new File(screenshotPath).getCanonicalPath());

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