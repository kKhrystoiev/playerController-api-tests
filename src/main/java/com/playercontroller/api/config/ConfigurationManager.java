package com.playercontroller.api.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

@SuppressWarnings("java:S6548")
public class ConfigurationManager {

    private static final Logger log = LoggerFactory.getLogger(ConfigurationManager.class);
    private static volatile ConfigurationManager instance;
    private final Configuration configuration;

    private ConfigurationManager() {
        Properties properties = loadProperties();
        this.configuration = new Configuration(
              properties.getProperty("base.url"),
              Integer.parseInt(properties.getProperty("thread.count", "1")),
              Integer.parseInt(properties.getProperty("timeout.seconds", "10"))
        );
        log.info("Configuration loaded: baseUrl={}, threadCount={}",
              configuration.baseUrl(), configuration.threadCount());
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

    public Configuration getConfiguration() {
        return configuration;
    }

    private Properties loadProperties() {
        Properties properties = new Properties();
        try (InputStream input = getClass().getClassLoader()
              .getResourceAsStream("config/config.properties")) {
            if (input == null) {
                throw new ConfigurationException("config.properties not found in classpath");
            }
            properties.load(input);
        } catch (IOException e) {
            throw new ConfigurationException("Failed to load configuration properties", e);
        }
        return properties;
    }
}