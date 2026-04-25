package com.ecommerce.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;
    private static final String CONFIG_PATH = "src/main/resources/config/config.properties";

    public ConfigReader() {
        loadProperties();
    }

    private void loadProperties() {
        properties = new Properties();
        try (FileInputStream fis = new FileInputStream(CONFIG_PATH)) {
            properties.load(fis);
            Log.info("Config file loaded successfully");
        } catch (IOException e) {
            Log.error("Failed to load config file: " + e.getMessage());
            throw new RuntimeException("Config file not found at: " + CONFIG_PATH);
        }
    }

    /**
     * Get property value by key
     * @param key Property key
     * @return Property value or empty string if not found
     */
    public String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            Log.warn("Property not found: " + key);
            return "";
        }
        return value;
    }

    /**
     * Get property value by key with default value
     * @param key Property key
     * @param defaultValue Default value if property not found
     * @return Property value or default value
     */
    public String getProperty(String key, String defaultValue) {
        String value = properties.getProperty(key);
        return value != null ? value : defaultValue;
    }

    /**
     * Get integer property value
     * @param key Property key
     * @return Integer value or 0 if not found
     */
    public int getIntProperty(String key) {
        String value = getProperty(key);
        if (value.isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            Log.error("Failed to parse int property: " + key + " = " + value);
            return 0;
        }
    }

    /**
     * Get integer property value with default value
     * @param key Property key
     * @param defaultValue Default value if property not found or invalid
     * @return Integer value or default value
     */
    public int getIntProperty(String key, int defaultValue) {
        String value = properties.getProperty(key);
        if (value == null) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            Log.error("Failed to parse int property: " + key + " = " + value);
            return defaultValue;
        }
    }

    /**
     * Get boolean property value
     * @param key Property key
     * @return Boolean value or false if not found
     */
    public boolean getBooleanProperty(String key) {
        String value = getProperty(key);
        return Boolean.parseBoolean(value);
    }

    /**
     * Get boolean property value with default value
     * @param key Property key
     * @param defaultValue Default value if property not found
     * @return Boolean value or default value
     */
    public boolean getBooleanProperty(String key, boolean defaultValue) {
        String value = properties.getProperty(key);
        return value != null ? Boolean.parseBoolean(value) : defaultValue;
    }

    /**
     * Check if property exists
     * @param key Property key
     * @return true if property exists
     */
    public boolean hasProperty(String key) {
        return properties.containsKey(key);
    }

    /**
     * Reload properties from file
     */
    public void reload() {
        loadProperties();
        Log.info("Config reloaded");
    }
}