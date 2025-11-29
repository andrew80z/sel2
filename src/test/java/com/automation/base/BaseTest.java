package com.automation.base;

// WebDriver and browser management
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

// TestNG annotations and configuration
import org.testng.annotations.*;

import com.automation.config.TimeoutConfig;
import com.automation.utils.ScreenshotUtils;
import com.automation.constants.PageUrls;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

// Utilities for configuration
import java.time.Duration;
import java.util.Properties;
import java.io.File;
import java.io.IOException;

public class BaseTest {
    private String dataFilePath = "dataFiles/browser-config.json";
    private String currentEnvironment = "qa"; // Default environment

    private JsonNode loadEnvConfig() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            File configFile = new File(dataFilePath);
            return mapper.readTree(configFile);
        } catch (IOException e) {
            System.err.println("Error reading environment config: " + e.getMessage());
            return null;
        }
    }

    /**
     * Gets the base web URL for current environment
     */
    public String getWebURL() {
        return getWebURL(currentEnvironment);
    }

    /**
     * Gets the base web URL for specific environment
     */
    public String getWebURL(String environment) {
        JsonNode envConfig = loadEnvConfig();
        if (envConfig != null && envConfig.has(environment)) {
            return envConfig.get(environment).get("webURL").asText();
        }
        return "https://the-internet.herokuapp.com"; // fallback
    }

    /**
     * Navigate to a specific page in current environment
     */
    public void navigateToPage(String pagePath) {
        String baseUrl = getWebURL();
        String fullUrl = baseUrl + pagePath;
        navigateTo(fullUrl);
    }
    
    /**
     * Navigate to a specific page using PageUrls enum
     * Best practice: Type-safe URL navigation
     */
    public void navigateToPage(PageUrls pageUrl) {
        String baseUrl = getWebURL();
        String fullUrl = pageUrl.getFullUrl(baseUrl);
        navigateTo(fullUrl);
    }

    /**
     * Set the environment for testing (dev, qa, staging, prod)
     */
    public void setEnvironment(String environment) {
        this.currentEnvironment = environment;
        System.out.println("🌍 Environment set to: " + environment);
    }

    /**
     * Gets environment from command line argument or uses default
     */
    private String getEnvironmentFromCommandLine() {
        String envFromCmd = System.getProperty("environment");

        if (envFromCmd != null && !envFromCmd.isEmpty()) {
            System.out.println("🌍 Environment from command line: " + envFromCmd);
            return envFromCmd.toLowerCase();
        }

        // Default to qa if not specified
        System.out.println("🌍 Environment defaulting to: qa");
        return "qa";
    }

    private String getBrowserFromConfig() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            File configFile = new File(dataFilePath);
            JsonNode config = mapper.readTree(configFile);

            // Priority order: chrome -> firefox -> edge
            if (config.has("chrome")) {
                return "chrome";
            } else if (config.has("firefox")) {
                return "firefox";
            } else if (config.has("edge")) {
                return "edge";
            }

            return "chrome"; // ultimate fallback
        } catch (IOException e) {
            System.err.println("Error reading browser config: " + e.getMessage());
            return "chrome";
        }
    }

    // 1. WebDriver instance (protected so child classes can access)
    protected static WebDriver driver;

    // 2. Configuration properties
    protected Properties config;
    
    // Track current test name for screenshots
    protected String currentTestName;

    // 3. Setup method (runs before each test)
    @BeforeMethod
    public void setUp(java.lang.reflect.Method method) {
        // Track current test name
        currentTestName = method.getName();
        
        // Get environment from command line
        String environment = getEnvironmentFromCommandLine();
        setEnvironment(environment);

        String browserType = getBrowserFromCommandLine();
        // Set browser for TimeoutConfig
        TimeoutConfig.setBrowser(browserType);

        setupDriver(browserType);

        // Apply timeouts from config
        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(TimeoutConfig.getImplicitWaitTimeout()))
                .pageLoadTimeout(Duration.ofSeconds(TimeoutConfig.getPageLoadTimeout()));
    }

    /**
     * Gets headless mode from command line argument
     */
    private boolean getHeadlessMode() {
        String headlessFromCmd = System.getProperty("headless");

        if (headlessFromCmd != null) {
            boolean isHeadless = Boolean.parseBoolean(headlessFromCmd);
            System.out.println("🕶️ Headless mode from command line: " + isHeadless);
            return isHeadless;
        }

        // Default to false (show browser window)
        return false;
    }

    /**
     * Gets browser type from command line argument or config fallback
     */
    private String getBrowserFromCommandLine() {
        // Try to get from system property first
        String browserFromCmd = System.getProperty("browser");

        if (browserFromCmd != null && !browserFromCmd.isEmpty()) {
            System.out.println("🖥️ Browser from command line: " + browserFromCmd);
            return browserFromCmd.toLowerCase();
        }

        // Fallback to config file
        String browserFromConfig = getBrowserFromConfig();
        System.out.println("📄 Browser from config: " + browserFromConfig);
        return browserFromConfig;
    }

    private void setupDriver(String browserType) {
        // Suppress Chrome DevTools Protocol warnings and logging
        System.setProperty("webdriver.chrome.verboseLogging", "false");
        System.setProperty("webdriver.chrome.silentOutput", "true");
        System.setProperty("java.util.logging.config.file", "logging.properties");

        boolean isHeadless = getHeadlessMode();

        switch (browserType.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                // Suppress CDP warnings and logging
                chromeOptions.addArguments("--disable-dev-shm-usage");
                chromeOptions.addArguments("--disable-extensions");
                chromeOptions.addArguments("--disable-logging");
                chromeOptions.addArguments("--disable-web-security");
                chromeOptions.addArguments("--silent");
                chromeOptions.addArguments("--log-level=3");
                chromeOptions.setExperimentalOption("excludeSwitches", new String[] { "enable-logging" });
                chromeOptions.setExperimentalOption("useAutomationExtension", false);
                if (isHeadless) {
                    chromeOptions.addArguments("--headless");
                    chromeOptions.addArguments("--disable-gpu");
                    chromeOptions.addArguments("--no-sandbox");
                    System.out.println("🕶️ Running Chrome in headless mode");
                }
                driver = new ChromeDriver(chromeOptions);
                break;
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                if (isHeadless) {
                    firefoxOptions.addArguments("--headless");
                    System.out.println("🕶️ Running Firefox in headless mode");
                }
                driver = new FirefoxDriver(firefoxOptions);
                break;
            case "edge":
                WebDriverManager.edgedriver().setup();
                EdgeOptions edgeOptions = new EdgeOptions();
                if (isHeadless) {
                    edgeOptions.addArguments("--headless");
                    edgeOptions.addArguments("--disable-gpu");
                    edgeOptions.addArguments("--no-sandbox");
                    System.out.println("🕶️ Running Edge in headless mode");
                }
                driver = new EdgeDriver(edgeOptions);
                break;
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions defaultOptions = new ChromeOptions();
                // Suppress CDP warnings and logging
                defaultOptions.addArguments("--disable-dev-shm-usage");
                defaultOptions.addArguments("--disable-extensions");
                defaultOptions.addArguments("--disable-logging");
                defaultOptions.addArguments("--disable-web-security");
                defaultOptions.addArguments("--silent");
                defaultOptions.addArguments("--log-level=3");
                defaultOptions.setExperimentalOption("excludeSwitches", new String[] { "enable-logging" });
                defaultOptions.setExperimentalOption("useAutomationExtension", false);
                if (isHeadless) {
                    defaultOptions.addArguments("--headless");
                    defaultOptions.addArguments("--disable-gpu");
                    defaultOptions.addArguments("--no-sandbox");
                    System.out.println("🕶️ Running Chrome (default) in headless mode");
                }
                driver = new ChromeDriver(defaultOptions);
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    // 4. Teardown method (runs after each test)
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            try {
                if (currentTestName != null) {
                    ScreenshotUtils.takeScreenshotAndAddToReport(driver, currentTestName, "📸 Final test result");
                }
            } catch (Exception e) {
                System.out.println("Could not take final screenshot: " + e.getMessage());
            }
            driver.quit();
        }
    }

    // 5. Utility methods (common actions)
    public void waitForPageLoad() {
        try {
            Thread.sleep(2000); // Simple wait - can be enhanced
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void takeScreenshot() {
        if (driver != null) {
            // Get current test method name
            String testName = Thread.currentThread().getStackTrace()[2].getMethodName();
            ScreenshotUtils.takeScreenshot(driver, testName);
        }
    }

    /**
     * Take screenshot and add to TestNG report
     */
    public void takeScreenshotWithDescription(String description) {
        if (driver != null) {
            String testName = Thread.currentThread().getStackTrace()[2].getMethodName();
            ScreenshotUtils.takeScreenshotAndAddToReport(driver, testName, description);
        }
    }

    /**
     * Take screenshot on test failure
     */
    public void takeFailureScreenshot() {
        if (driver != null) {
            String testName = Thread.currentThread().getStackTrace()[2].getMethodName();
            ScreenshotUtils.takeFailureScreenshot(driver, testName);
        }
    }

    public void navigateTo(String url) {
        if (driver != null) {
            driver.get(url);
            System.out.println("🌐 Navigated to: " + url);
        }
    }

    public String getPageTitle() {
        return driver != null ? driver.getTitle() : "";
    }
}