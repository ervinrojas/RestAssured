package org.example.config;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.util.Optional;
import java.util.Properties;

public class ApplicationProperties {

    private static final String APPLICATION_PREFIX = "application";
    private static final String APPLICATION_SUFFIX = "properties";
    private static final Logger logger = LogManager.getLogger(ApplicationProperties.class);

    public static Properties loadPropertiesFile(){
        String environment = Optional.ofNullable(System.getenv("env"))
                .orElse("dev");

        String fileName = String.format("%s-%s.%s", APPLICATION_PREFIX, environment, APPLICATION_SUFFIX);

        logger.info("Property file to read {}", fileName);

        Properties prop = new Properties();
        try {
            prop.load(ApplicationProperties.class.getClassLoader().getResourceAsStream(fileName));
        }catch (IOException e){
            e.printStackTrace();
            logger.error("Unable to load the file {}", fileName);
        }
        return prop;
    }
}
