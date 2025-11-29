package com.automation.pages;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.automation.base.BasePage;

public class FloatingMenuPage extends BasePage {
    // Constructor
    public FloatingMenuPage(WebDriver driver) {
        super(driver); // Calls BasePage(WebDriver driver) constructor
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "row")
    public WebElement pageTextFirst;

    @FindBy(id = "menu")
    public WebElement menuContent;

    public String[] getMenuContentText(WebElement actualMenu) {
        System.out.println("Raw menu text: " + actualMenu.getText());
        
        // Find all <li> elements within the menu
        List<WebElement> menuItems = actualMenu.findElements(By.tagName("li"));
        List<String> menuTexts = new ArrayList<>();
        
        System.out.println("Found " + menuItems.size() + " menu items:");
        for (WebElement item : menuItems) {
            String itemText = item.getText().trim();
            if (!itemText.isEmpty()) {
                menuTexts.add(itemText);
                System.out.println("  - " + itemText);
            }
        }
        return menuTexts.toArray(new String[0]);
    }

    public int countWordsInText(String text) {
        // Split the string by spaces and convert to ArrayList
        String[] wordsArray = text.split(" ");
        List<String> myText = new ArrayList<>(Arrays.asList(wordsArray));
        System.out.println("Element" + myText);
        // Count words using foreach
        int wordCount = 0;
        for (String word : myText) {

            if (!word.trim().isEmpty()) { // Only count non-empty words
                wordCount++;
            }
        }

        return wordCount;
    }
}
