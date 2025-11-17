package config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Configurable Configuration Manager
 * Reads settings from properties file - no more hardcoded values!
 */
public class ConfigManager {

    private static final Logger logger = LoggerFactory.getLogger(ConfigManager.class);
    private static final Properties properties = new Properties();
    private static final String CONFIG_FILE = "config.properties";

    static {
        loadProperties();
    }

    /**
     * Load configuration from properties file
     */
    private static void loadProperties() {
        try (InputStream inputStream = ConfigManager.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (inputStream != null) {
                properties.load(inputStream);
                logger.info("✅ Configuration loaded successfully from {}", CONFIG_FILE);
            } else {
                logger.error("❌ Could not find {} in classpath", CONFIG_FILE);
                loadDefaultProperties();
            }
        } catch (IOException e) {
            logger.error("❌ Error loading configuration: {}", e.getMessage());
            loadDefaultProperties();
        }
    }

    /**
     * Load default properties if config file is not found
     */
    private static void loadDefaultProperties() {
        logger.warn("⚠️  Loading default configuration...");
        properties.setProperty("federation.api.base.url", "https://audience-manager.india.airtel.com");
        properties.setProperty("federation.api.endpoint", "/adtechfederation/federation/user/profile");
        properties.setProperty("federation.api.key", "OGE2YWFjZjUtZTNiYi01MDkxLTUyMGEtNTc5NDUzODJlYzIx");
        properties.setProperty("federation.api.header.source", "PROMOTION");
        properties.setProperty("federation.api.header.clientName", "PROMOTION_RECHARGE");
        properties.setProperty("federation.api.header.version", "V1");
        properties.setProperty("test.data.si", "918791913232");
        properties.setProperty("test.data.rtn", "6789123456");
        properties.setProperty("test.expected.circle", "Delhi");
        properties.setProperty("test.expected.si.lob", "POSTPAID");
        properties.setProperty("http.timeout.connect", "30");
        properties.setProperty("http.timeout.read", "30");
        properties.setProperty("ssl.relaxed.validation", "true");
        properties.setProperty("ssl.allow.all.hostnames", "true");
        properties.setProperty("performance.response.time.threshold.ms", "1000");
    }

    /**
     * Get property value with fallback
     */
    private static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    /**
     * Get integer property value with fallback
     */
    private static int getIntProperty(String key, int defaultValue) {
        try {
            return Integer.parseInt(getProperty(key, String.valueOf(defaultValue)));
        } catch (NumberFormatException e) {
            logger.warn("⚠️  Invalid integer value for {}, using default: {}", key, defaultValue);
            return defaultValue;
        }
    }

    /**
     * Get boolean property value with fallback
     */
    private static boolean getBooleanProperty(String key, boolean defaultValue) {
        try {
            return Boolean.parseBoolean(getProperty(key, String.valueOf(defaultValue)));
        } catch (Exception e) {
            logger.warn("⚠️  Invalid boolean value for {}, using default: {}", key, defaultValue);
            return defaultValue;
        }
    }

    // API Configuration - Now configurable!
    public static String getBaseUrl() {
        return getProperty("federation.api.base.url", "https://audience-manager.india.airtel.com");
    }

    public static String getEndpoint() {
        return getProperty("federation.api.endpoint", "/adtechfederation/federation/user/profile");
    }

    public static String getApiKey() {
        return getProperty("federation.api.key", "OGE2YWFjZjUtZTNiYi01MDkxLTUyMGEtNTc5NDUzODJlYzIx");
    }

    // Headers - Now configurable!
    public static String getSource() {
        return getProperty("federation.api.header.source", "PROMOTION");
    }

    public static String getClientName() {
        return getProperty("federation.api.header.clientName", "PROMOTION_RECHARGE");
    }

    public static String getVersion() {
        return getProperty("federation.api.header.version", "V1");
    }

    // Test Data - Now configurable!
    public static String getTestSi() {
        return getProperty("test.data.si", "918791913232");
    }

    public static String getTestRtn() {
        return getProperty("test.data.rtn", "6789123456");
    }

    // Expected Values - Now configurable!
    public static String getExpectedCircle() {
        return getProperty("test.expected.circle", "Delhi");
    }

    public static String getExpectedSiLob() {
        return getProperty("test.expected.si.lob", "POSTPAID");
    }

    // HTTP Configuration - Now configurable!
    public static int getConnectTimeout() {
        return getIntProperty("http.timeout.connect", 30);
    }

    public static int getReadTimeout() {
        return getIntProperty("http.timeout.read", 30);
    }

    // SSL Configuration - Now configurable!
    public static boolean isSslRelaxedValidation() {
        return getBooleanProperty("ssl.relaxed.validation", true);
    }

    public static boolean isSslAllowAllHostnames() {
        return getBooleanProperty("ssl.allow.all.hostnames", true);
    }

    // Performance Configuration - Now configurable!
    public static int getResponseTimeThreshold() {
        return getIntProperty("performance.response.time.threshold.ms", 1000);
    }

    /**
     * Print current configuration (for debugging)
     */
    public static void printConfiguration() {
        logger.info("\n🔧 Current Configuration:");
        logger.info("==========================");
        logger.info("Base URL: {}", getBaseUrl());
        logger.info("Endpoint: {}", getEndpoint());
        logger.info("API Key: {}...", getApiKey().substring(0, 10));
        logger.info("Source: {}", getSource());
        logger.info("Client Name: {}", getClientName());
        logger.info("Version: {}", getVersion());
        logger.info("Test SI: {}", getTestSi());
        logger.info("Test RTN: {}", getTestRtn());
        logger.info("Expected Circle: {}", getExpectedCircle());
        logger.info("Expected SI LOB: {}", getExpectedSiLob());
        logger.info("Connect Timeout: {}s", getConnectTimeout());
        logger.info("Read Timeout: {}s", getReadTimeout());
        logger.info("SSL Relaxed Validation: {}", isSslRelaxedValidation());
        logger.info("SSL Allow All Hostnames: {}", isSslAllowAllHostnames());
        logger.info("Response Time Threshold: {}ms", getResponseTimeThreshold());
        logger.info("==========================\n");
    }
}
