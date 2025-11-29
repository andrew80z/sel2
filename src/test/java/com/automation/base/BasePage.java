package com.automation.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.automation.config.TimeoutConfig;

import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class BasePage {
    // WebDriver instance (protected so child classes can access)
    protected WebDriver driver;
    
    // Constructor to initialize driver
    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    protected WebElement waitAndClickElement(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(TimeoutConfig.getExplicitWaitTimeout()));
        WebElement clickableElement = wait.until(ExpectedConditions.elementToBeClickable(element));
        clickableElement.click();
        return clickableElement;
    }

    protected WebElement waitAndInput(WebElement element, Object value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(TimeoutConfig.getExplicitWaitTimeout()));
        WebElement inputElement = wait.until(ExpectedConditions.elementToBeClickable(element));
        inputElement.clear();
        inputElement.sendKeys(String.valueOf(value));
        return inputElement;
    }
}
