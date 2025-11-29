package com.automation.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.Reporter;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Utility class for taking and managing screenshots during test execution
 */
public class ScreenshotUtils {
    
    private static final String SCREENSHOT_DIR = "target/surefire-reports/screenshots/";
    
    /**
     * Takes a screenshot and saves it to the screenshots directory
     * @param driver WebDriver instance
     * @param testName Name of the test for screenshot naming
     * @return Path to the saved screenshot
     */
    public static String takeScreenshot(WebDriver driver, String testName) {
        try {
            // Create screenshots directory if it doesn't exist
            File screenshotDir = new File(SCREENSHOT_DIR);
            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }
            
            // Take screenshot
            TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
            File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
            
            // Generate filename with timestamp
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            String fileName = testName + "_" + timestamp + ".png";
            String filePath = SCREENSHOT_DIR + fileName;
            
            // Copy screenshot to target directory
            Files.copy(sourceFile.toPath(), Paths.get(filePath), StandardCopyOption.REPLACE_EXISTING);
            
            return filePath;
        } catch (IOException e) {
            System.err.println("Failed to take screenshot: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Takes a screenshot and adds it to TestNG report
     * @param driver WebDriver instance
     * @param testName Name of the test
     * @param stepDescription Description of the test step
     */
    public static void takeScreenshotAndAddToReport(WebDriver driver, String testName, String stepDescription) {
        String screenshotPath = takeScreenshot(driver, testName);
        
        if (screenshotPath != null) {
            // Convert absolute path to relative path for HTML report
            String relativePath = "screenshots/" + Paths.get(screenshotPath).getFileName().toString();
            
            // Add screenshot to TestNG report with HTML img tag
            String logMessage = String.format(
                "%s<br/><img src='%s' alt='Screenshot' style='max-width:600px; border:1px solid #ccc;'/><br/>", 
                stepDescription, 
                relativePath
            );
            
            Reporter.log(logMessage);
            System.out.println("📸 Screenshot taken: " + stepDescription);
        }
    }
    
    /**
     * Takes a screenshot on test failure
     * @param driver WebDriver instance
     * @param testName Name of the failed test
     * @return Path to the screenshot
     */
    public static String takeFailureScreenshot(WebDriver driver, String testName) {
        String screenshotPath = takeScreenshot(driver, testName + "_FAILED");
        
        if (screenshotPath != null) {
            String relativePath = "screenshots/" + Paths.get(screenshotPath).getFileName().toString();
            
            String logMessage = String.format(
                "❌ Test Failed - Screenshot:<br/><img src='%s' alt='Failure Screenshot' style='max-width:600px; border:2px solid red;'/><br/>", 
                relativePath
            );
            
            Reporter.log(logMessage);
            System.out.println("📸 Failure screenshot taken for: " + testName);
        }
        
        return screenshotPath;
    }
}