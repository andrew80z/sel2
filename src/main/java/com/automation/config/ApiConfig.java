package com.automation.config;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ApiConfig {
    private static final String CONFIG_PATH = "dataFiles/envs.json";

    private static String getCurrentEnvironment() {
        String envFromCmd = System.getProperty("enviroment");
        if (envFromCmd != null && !envFromCmd.isEmpty()) {
            return envFromCmd.toLowerCase();
        }

        return "qa"; // fallback
    }

    public static String getApiURL() {
        String environment = getCurrentEnvironment();

        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode config = mapper.readTree(new File(CONFIG_PATH));

            if (config.has(environment)) {
                JsonNode envConfig = config.get(environment);
                if (envConfig.has("apiURL")) {
                    return envConfig.get("apiURL").asText();
                }
            }
        } catch (IOException e) {
            System.err.println("Could not load API config: " + e.getMessage());
        }

        return "https://jsonplaceholder.typicode.com"; // fallback
    }
}
