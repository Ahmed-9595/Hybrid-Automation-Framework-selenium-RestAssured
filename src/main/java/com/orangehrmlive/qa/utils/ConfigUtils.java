package com.orangehrmlive.qa.utils;

import java.util.Properties;

public class ConfigUtils {
    private final Properties properties;
    private static ConfigUtils configUtils;
    private static ThreadLocal<String> language = new ThreadLocal<>();

    private ConfigUtils() {
        // Availability to Handle Different Environments
        String environment = System.getProperty("environment", "dev");
        System.out.println("ConfigUtils: Environment set to: " + environment);
        switch (environment.toLowerCase()) {
            case "dev" ->
                    properties = new PropertiesUtils().propertiesLoad("src/main/java/com/orangehrmlive/qa/config/dev.properties");
            case "live" ->
                    properties = new PropertiesUtils().propertiesLoad("src/main/java/com/orangehrmlive/qa/config/live.properties");
            default -> throw new RuntimeException("the environment doesn't exist");
        }
    }

    public static ConfigUtils getInstance() {
        if (configUtils == null) {
            configUtils = new ConfigUtils();
        }
        return configUtils;

    }

    public String getUrl(String key) {
        String property = properties.getProperty(key);
        System.out.println("the url is : "+ property);
        if (property != null) {
            return property;
        }
        throw new RuntimeException("Login page URL doesn't exist in property file for key: " + key);
    }





}



