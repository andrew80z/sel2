package com.automation.constants;

public enum ApiEndpoints {
    POSTS_URL("/posts"),
    COMMENTS_URL("/comments");

    private final String path;

    ApiEndpoints(String path) {
        this.path = path;
    }

    public String getApiPath() {
        return path;
    }

    public String getFullApiUrl(String baseUrl) {
        return baseUrl + path;
    }

    @Override
    public String toString() {
        return path;
    }
}
