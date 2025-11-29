package com.automation.constants;

/**
 * Enum containing all page URLs used in the test suite
 * Best practice: Centralized URL management with descriptive names
 */
public enum PageUrls {
    
    // Authentication pages
    LOGIN_PAGE("/login"),
    LOGOUT_PAGE("/logout"),
    
    // Main application pages
    HOME_PAGE("/"),
    FLOATING_MENU_PAGE("/floating_menu"),
    DROPDOWN_PAGE("/dropdown"),
    CHECKBOXES_PAGE("/checkboxes"),
    BASIC_AUTH_PAGE("/basic_auth"),
    FORM_AUTHENTICATION_PAGE("/form_authentication"),
    
    // Dynamic content pages
    DYNAMIC_CONTENT_PAGE("/dynamic_content"),
    DYNAMIC_CONTROLS_PAGE("/dynamic_controls"),
    DYNAMIC_LOADING_PAGE("/dynamic_loading"),
    
    // File operations
    FILE_UPLOAD_PAGE("/upload"),
    FILE_DOWNLOAD_PAGE("/download"),
    
    // Frame and window handling
    NESTED_FRAMES_PAGE("/nested_frames"),
    IFRAME_PAGE("/iframe"),
    MULTIPLE_WINDOWS_PAGE("/windows"),
    
    // User interactions
    DRAG_AND_DROP_PAGE("/drag_and_drop"),
    HOVERS_PAGE("/hovers"),
    CONTEXT_MENU_PAGE("/context_menu"),
    
    // Tables and data
    SORTABLE_DATA_TABLES_PAGE("/tables"),
    
    // Alerts and notifications
    JAVASCRIPT_ALERTS_PAGE("/javascript_alerts"),
    NOTIFICATION_MESSAGES_PAGE("/notification_message"),
    
    // Status codes
    STATUS_CODES_PAGE("/status_codes"),
    BROKEN_IMAGES_PAGE("/broken_images");
    
    private final String path;
    
    PageUrls(String path) {
        this.path = path;
    }
    
    public String getPath() {
        return path;
    }
    
    public String getFullUrl(String baseUrl) {
        return baseUrl + path;
    }
    
    @Override
    public String toString() {
        return path;
    }
}