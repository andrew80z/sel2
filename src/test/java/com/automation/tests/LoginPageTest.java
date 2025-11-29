package com.automation.tests;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.automation.base.BaseTest;
import com.automation.constants.PageUrls;
import com.automation.pages.LoginPage;

public class LoginPageTest extends BaseTest {

    private LoginPage loginPage;

    @BeforeClass
    public void setTestEnvironment() {
        // Set environment for this test class
        // setEnvironment("dev"); // or "qa", "staging", "prod"
    }

    @Test
    public void testValidLogin() {
        Reporter.log("🚀 Starting login test...<br/>");
        
        // Go to login page
        Reporter.log("📍 Navigating to login page...<br/>");
        navigateToPage(PageUrls.LOGIN_PAGE);
        Reporter.log("✅ Navigation completed. Current URL: " + driver.getCurrentUrl() + "<br/>");
        
        loginPage = new LoginPage(driver);
        Reporter.log("🔧 Login page object initialized<br/>");
        
        // Rest of your test remains the same...
        Reporter.log("👤 Entering username: test<br/>");
        loginPage.enterUsername("test");
        
        Reporter.log("🔐 Entering password<br/>");
        loginPage.enterPassword("SuperSecretPassword!");
        
        Reporter.log("🖱️ Clicking login button<br/>");
        loginPage.clickLogin();
        
        Reporter.log("🔍 Checking for error message...<br/>");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed());
        Reporter.log("✅ Error message displayed as expected<br/>");
        
        // Single screenshot at the end showing final result
        takeScreenshotWithDescription("📸 Login page test completed");
        Reporter.log("🎯 Login test completed successfully!<br/>");
    }

}
