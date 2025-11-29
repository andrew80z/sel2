package com.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.automation.base.BasePage;

public class LoginPage extends BasePage {

    // Elements

    @FindBy(id = "username")
    private WebElement usernameInput;

    @FindBy(id = "password")
    private WebElement passInput;

    @FindBy(id = "flash")
    private WebElement errMessageLabel;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement submitButtom;

    // Constructor
    public LoginPage(WebDriver driver) {
        super(driver);  // Call BasePage constructor with driver
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Methods

    public void enterUsername(String username) {
        usernameInput.clear();
        waitAndInput(usernameInput, username);
    }

    public void enterPassword(String password) {
        waitAndInput(passInput, password);
    }

    public void clickLogin() {
        waitAndClickElement(submitButtom);
    }

    public boolean isErrorMessageDisplayed() {

        if (errMessageLabel.isDisplayed()) {
            return true;
        }
        return false;

    }

}
