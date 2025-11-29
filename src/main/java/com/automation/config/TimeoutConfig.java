package com.automation.config;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;

public class TimeoutConfig {
    private static final String CONFIG_PATH = "dataFiles/browser-config.json";
    private static JsonNode config;
    private static String currentBrowser = "chrome"; // Default

    static {
        loadConfig();
    }

    private static void loadConfig() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            config = mapper.readTree(new File(CONFIG_PATH));
        } catch (IOException e) {
            System.err.println("Could not load timeout config: " + e.getMessage());
        }
    }

    /**
     * Set the browser type for timeout configuration
     */
    public static void setBrowser(String browserType) {
        currentBrowser = browserType.toLowerCase();
    }

    /**
     * Get current browser being used
     */
    public static String getCurrentBrowser() {
        return currentBrowser;
    }

    public static int getExplicitWaitTimeout() {
        return getTimeout("explicitWait", 30);
    }

    public static int getImplicitWaitTimeout() {
        return getTimeout("implicitWait", 10);
    }

    public static int getPageLoadTimeout() {
        return getTimeout("pageLoadTimeout", 60);
    }

    public static int getTestMethodTimeout() {
        return getTimeout("testMethodTimeout", 300000);
    }

    private static int getTimeout(String timeoutType, int defaultValue) {
        try {
            if (config != null) {
                JsonNode browserConfig = config.get(currentBrowser);
                if (browserConfig != null && browserConfig.has(timeoutType)) {
                    return browserConfig.get(timeoutType).asInt();
                }
            }
        } catch (Exception e) {
            System.err.println("Error getting timeout for " + timeoutType + ": " + e.getMessage());
        }

        System.out.println("Using default " + timeoutType + ": " + defaultValue);
        return defaultValue;
    }

    public static int getApiTimeout() {
        return getTimeout("apiTimeout", 30000);
    }

    public static int getApiConnectionTimeout() {
        return getTimeout("apiConnectionTimeout", 10000);
    }
}