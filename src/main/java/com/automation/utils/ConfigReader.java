package com.automation.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties applicationProperties;
    private static Properties credentialsProperties;

    static {
        loadApplicationProperties();
        loadCredentialsProperties();
    }

    private static void loadApplicationProperties() {
        applicationProperties = new Properties();
        try (InputStream input = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config/application.properties")) {
            if (input == null) {
                System.out.println("Unable to find application.properties");
                return;
            }
            applicationProperties.load(input);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    private static void loadCredentialsProperties() {
        credentialsProperties = new Properties();
        try (InputStream input = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config/credentials.properties")) {
            if (input == null) {
                System.out.println("Unable to find credentials.properties");
                return;
            }
            credentialsProperties.load(input);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public static String getProperty(String key) {
        return applicationProperties.getProperty(key);
    }

    public static String getCredential(String key) {
        return credentialsProperties.getProperty(key);
    }

    public static String getBaseUrl() {
        return applicationProperties.getProperty("base.url");
    }

    public static String getGoogleLoginUrl() {
        return applicationProperties.getProperty("google.login.url");
    }

    public static String getApiBaseUrl() {
        return applicationProperties.getProperty("api.base.url");
    }

    public static String getApiPostsEndpoint() {
        return applicationProperties.getProperty("api.posts.endpoint");
    }

    public static String getApiUsersEndpoint() {
        return applicationProperties.getProperty("api.users.endpoint");
    }

    public static int getDefaultTimeout() {
        return Integer.parseInt(applicationProperties.getProperty("default.timeout", "30000"));
    }
}
