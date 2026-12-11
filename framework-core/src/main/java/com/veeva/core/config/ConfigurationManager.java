package com.veeva.core.config;

import com.veeva.core.exceptions.FrameworkException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigurationManager {
    private static volatile ConfigurationManager instance;
    private final Properties properties = new Properties();

    private ConfigurationManager() {
        String env = System.getProperty("env", "qa").toLowerCase();
        String resourcePath = "config/" + env + ".properties";
        try (InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream(resourcePath)) {
            if (is == null) {
                throw new FrameworkException("Configuration file not found on classpath: " + resourcePath);
            }
            properties.load(is);
        } catch (Exception e) {
            throw new FrameworkException("Failed to load configuration for environment: " + env, e);
        }
    }

    public static ConfigurationManager getInstance() {
        if (instance == null) {
            synchronized (ConfigurationManager.class) {
                if (instance == null) {
                    instance = new ConfigurationManager();
                }
            }
        }
        return instance;
    }

    public String get(String key) {
        String value = System.getProperty(key, properties.getProperty(key));
        if (value == null) {
            throw new FrameworkException("Missing required configuration key: " + key);
        }
        return value.trim();
    }

    public String getOrDefault(String key, String defaultValue) {
        return System.getProperty(key, properties.getProperty(key, defaultValue)).trim();
    }
}
