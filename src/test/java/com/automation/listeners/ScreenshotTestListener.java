package com.automation.listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import com.automation.utils.ScreenshotUtils;
import com.automation.base.BaseTest;
import org.openqa.selenium.WebDriver;

/**
 * TestNG listener to automatically capture screenshots on test failures
 */
public class ScreenshotTestListener implements ITestListener {
    
    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("❌ Test Failed: " + result.getMethod().getMethodName());
        
        // Get the test instance
        Object testInstance = result.getInstance();
        
        // Check if it's a BaseTest instance
        if (testInstance instanceof BaseTest) {
            try {
                // Access the static driver field directly
                java.lang.reflect.Field driverField = BaseTest.class.getDeclaredField("driver");
                driverField.setAccessible(true);
                WebDriver driver = (WebDriver) driverField.get(null); // null for static field
                
                if (driver != null) {
                    String testName = result.getMethod().getMethodName();
                    String screenshotPath = ScreenshotUtils.takeFailureScreenshot(driver, testName);
                    System.out.println("📸 Failure screenshot captured: " + screenshotPath);
                } else {
                    System.out.println("⚠️ Driver is null - cannot capture screenshot");
                }
            } catch (Exception e) {
                System.err.println("Failed to capture failure screenshot: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            System.out.println("⚠️ Test instance is not BaseTest - cannot capture screenshot");
        }
    }
    
    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("✅ Test Passed: " + result.getMethod().getMethodName());
    }
    
    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("🚀 Test Started: " + result.getMethod().getMethodName());
    }
    
    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("⏭️ Test Skipped: " + result.getMethod().getMethodName());
        
        // Optionally capture screenshot on skip as well
        Object testInstance = result.getInstance();
        if (testInstance instanceof BaseTest) {
            try {
                java.lang.reflect.Field driverField = BaseTest.class.getDeclaredField("driver");
                driverField.setAccessible(true);
                WebDriver driver = (WebDriver) driverField.get(null); // null for static field
                
                if (driver != null) {
                    String testName = result.getMethod().getMethodName();
                    ScreenshotUtils.takeScreenshot(driver, testName + "_SKIPPED");
                    System.out.println("📸 Screenshot captured for skipped test: " + testName);
                }
            } catch (Exception e) {
                System.err.println("Failed to capture skip screenshot: " + e.getMessage());
            }
        }
    }
}