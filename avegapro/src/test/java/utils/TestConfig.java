package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class TestConfig {

    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream stream = TestConfig.class.getClassLoader().getResourceAsStream("test-config.properties")) {
            if (stream != null) {
                PROPERTIES.load(stream);
            }
        } catch (IOException e) {
            throw new RuntimeException("Unable to load test-config.properties", e);
        }
    }

    public static String get(String key) {
        String value = System.getProperty(key);
        if (value != null && !value.isBlank()) {
            return value;
        }

        value = System.getenv(key.toUpperCase().replace('.', '_'));
        if (value != null && !value.isBlank()) {
            return value;
        }

        value = PROPERTIES.getProperty(key);
        return value != null && !value.isBlank() ? value : null;
    }
}
