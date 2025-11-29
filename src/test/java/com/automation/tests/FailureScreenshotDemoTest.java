package com.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.Reporter;
import com.automation.base.BaseTest;
import com.automation.constants.PageUrls;

/**
 * Demo test to show automatic failure screenshot functionality
 */
public class FailureScreenshotDemoTest extends BaseTest {

    @Test
    public void testThatWillPass() {
        Reporter.log("🟢 This test will pass<br/>");
        navigateToPage(PageUrls.FLOATING_MENU_PAGE);
        Reporter.log("✅ Navigation successful<br/>");
        
        // Take screenshot of successful page load
        takeScreenshotWithDescription("📸 Successful test - page loaded correctly");
        
        // This assertion will pass
        Assert.assertTrue(true, "This should pass");
        Reporter.log("✅ Test passed - no failure screenshot needed<br/>");
    }

    @Test
    public void testThatWillFail() {
        Reporter.log("🔴 This test will intentionally fail to demo failure screenshots<br/>");
        navigateToPage(PageUrls.FLOATING_MENU_PAGE);
        Reporter.log("✅ Navigation completed before failure<br/>");
        
        // Wait a moment to ensure page is fully loaded for screenshot
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        Reporter.log("⚠️ About to trigger failure...<br/>");
        
        // This assertion will fail and trigger automatic screenshot
        Assert.assertTrue(false, "Intentional failure to demo screenshot capture");
    }
}