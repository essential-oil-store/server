package util;

import java.io.InputStream;
import java.util.Properties;

import exception.ConfigurationException;

public class PropertiesUtil {
    /**
     * Load properties from a file in the resources/properties directory
     * @param fileName The name of the properties file (e.g., "database/sqlserver-jdbc.properties")
     * @return Properties object containing the loaded properties
     */
    public static Properties loadProperties(String fileName) {
        Properties props = new Properties();
        try {
            String resourcePath = "properties/" + fileName + ".properties";
            
            InputStream inputStream = PropertiesUtil.class.getClassLoader()
                    .getResourceAsStream(resourcePath);
            
            if (inputStream == null) {
                throw new ConfigurationException("Properties file not found: " + resourcePath);
            }
            
            props.load(inputStream);
            inputStream.close();
        } catch (ConfigurationException e) {
            throw e;
        } catch (Exception e) {
            throw new ConfigurationException("Failed to load properties from file: " + fileName, e);
        }
        return props;
    }

    /**
     * Get a property value from a properties file
     * @param fileName The name of the properties file
     * @param key The property key
     * @return The property value, or null if not found
     */
    public static String getProperty(String fileName, String key) {
        Properties props = loadProperties(fileName);
        return props.getProperty(key);
    }

    /**
     * Get a property value from a properties file with a default value
     * @param fileName The name of the properties file
     * @param key The property key
     * @param defaultValue Default value if property not found
     * @return The property value or default value
     */
    public static String getProperty(String fileName, String key, String defaultValue) {
        Properties props = loadProperties(fileName);
        return props.getProperty(key, defaultValue);
    }
}
