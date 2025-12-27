package com.portfolio.autotests.config;

import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class TestConfig {

    private static final String CONFIG_PATH_SYS_PROP = "config";
    private static final String DEFAULT_CONFIG_PATH = "src/test/resources/config.properties";

    private static final TestConfig INSTANCE = new TestConfig();

    private final Properties props = new Properties();

    private TestConfig() {
        String path = System.getProperty(CONFIG_PATH_SYS_PROP, DEFAULT_CONFIG_PATH);

        try {
            // 1) Try filesystem path
            if (Files.exists(Path.of(path))) {
                try (InputStream is = new FileInputStream(path)) {
                    props.load(is);
                    return;
                }
            }

            // 2) Try classpath resource
            String normalized = path.startsWith("/") ? path.substring(1) : path;
            try (InputStream is = TestConfig.class.getClassLoader().getResourceAsStream(normalized)) {
                if (is != null) {
                    props.load(is);
                }
            }
        } catch (Exception e) {
            throw new IllegalStateException("Failed to load config from: " + path, e);
        }
    }

    public static TestConfig get() {
        return INSTANCE;
    }

    public String getString(String key) {
        String sys = System.getProperty(key);
        if (sys != null && !sys.isBlank()) {
            return sys;
        }
        String value = props.getProperty(key);
        if (value == null) {
            throw new IllegalArgumentException("Missing required config property: " + key);
        }
        return value.trim();
    }

    public String getString(String key, String defaultValue) {
        String sys = System.getProperty(key);
        if (sys != null && !sys.isBlank()) {
            return sys.trim();
        }
        String value = props.getProperty(key);
        return value == null ? defaultValue : value.trim();
    }

    public boolean getBoolean(String key, boolean defaultValue) {
        String raw = getString(key, String.valueOf(defaultValue));
        return Boolean.parseBoolean(raw);
    }

    public int getInt(String key, int defaultValue) {
        String raw = getString(key, String.valueOf(defaultValue));
        return Integer.parseInt(raw);
    }
}
