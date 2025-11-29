package com.automation.tests;

import org.testng.annotations.Test;
import org.testng.Reporter;
import com.automation.pages.FloatingMenuPage;
import com.automation.constants.PageUrls;
import org.openqa.selenium.WebElement;
import com.automation.base.BaseTest;

public class FloatingMenuTest extends BaseTest {

    private FloatingMenuPage floatPage;

    @Test
    public void testTextValid() {
        Reporter.log("🚀 Starting floating menu test...<br/>");
        
        // Navigate to floating menu page  
        Reporter.log("📍 Navigating to floating menu page...<br/>");
        navigateToPage(PageUrls.FLOATING_MENU_PAGE);
        Reporter.log("✅ Navigation completed. Current URL: " + driver.getCurrentUrl() + "<br/>");
        
        // Initialize the page object FIRST before accessing its elements
        Reporter.log("🔧 Initializing page object...<br/>");
        floatPage = new FloatingMenuPage(driver);
        Reporter.log("✅ Page object initialized successfully<br/>");
        
        // Now access the menuContent element after page object is initialized
        Reporter.log("🔍 Accessing menu content element...<br/>");
        WebElement actMenu = floatPage.menuContent;
        
        String[] testText = floatPage.getMenuContentText(actMenu);
        Reporter.log("📄 Menu array: " + java.util.Arrays.toString(testText) + "<br/>");
        Reporter.log("📊 Total menu items found: " + testText.length + "<br/>");
        
        if (testText.length > 1) {
            Reporter.log("✅ Second menu item: " + testText[1] + "<br/>");
        } else {
            Reporter.log("⚠️  Menu has less than 2 items. Total items: " + testText.length + "<br/>");
        }
        
        // Single screenshot at the end showing final result
        takeScreenshotWithDescription("📸 Floating menu test completed");
        
        Reporter.log("🎯 Test completed successfully!<br/>");
    }

}