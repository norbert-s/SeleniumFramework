package testSetup.configreader;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static final Properties PROPERTIES = loadProperties();

    private static Properties loadProperties() {
        Properties properties = new Properties();
        try (InputStream inputStream = ConfigReader.class.getClassLoader().getResourceAsStream("data.properties")) {
            if (inputStream == null) {
                throw new IOException("data.properties not found on the classpath");
            }
            properties.load(inputStream);
        } catch (IOException e) {
            throw new IllegalStateException("Unable to load application configuration", e);
        }
        return properties;
    }

    public synchronized static Properties getProps() {
        return PROPERTIES;
    }

    public String getPropertyValue(String key) {
        String systemProperty = System.getProperty(key);
        return systemProperty == null ? PROPERTIES.getProperty(key) : systemProperty;
    }

    public String getRequiredProperty(String key) {
        String value = getPropertyValue(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Required configuration property is missing: " + key);
        }
        return value;
    }
}