package com.automation.constants;

/**
 * Test data constants used across the test suite
 * Best practice: Centralized test data management
 */
public final class TestData {
    
    // Prevent instantiation
    private TestData() {
        throw new AssertionError("TestData class should not be instantiated");
    }
    
    // Login credentials
    public static final class LoginCredentials {
        public static final String VALID_USERNAME = "tomsmith";
        public static final String VALID_PASSWORD = "SuperSecretPassword!";
        public static final String INVALID_USERNAME = "invaliduser";
        public static final String INVALID_PASSWORD = "wrongpassword";
    }
    
    // Expected messages
    public static final class Messages {
        public static final String LOGIN_SUCCESS = "You logged into a secure area!";
        public static final String LOGIN_FAILURE = "Your username is invalid!";
        public static final String LOGOUT_SUCCESS = "You logged out of the secure area!";
    }
    
    // Timeouts (in seconds)
    public static final class Timeouts {
        public static final int SHORT_WAIT = 5;
        public static final int MEDIUM_WAIT = 10;
        public static final int LONG_WAIT = 30;
    }
    
    // File paths
    public static final class FilePaths {
        public static final String TEST_UPLOAD_FILE = "src/test/resources/testfile.txt";
        public static final String SCREENSHOT_DIR = "test-output/screenshots/";
    }
}