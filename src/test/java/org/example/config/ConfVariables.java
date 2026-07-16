package org.example.config;

import java.util.Optional;

public class ConfVariables {

    public static String getHost(){
        return Optional.ofNullable(System.getenv("host"))
                .orElse((String) org.example.config.ApplicationProperties.loadPropertiesFile().get("host"));
    }

    public static String getPath(){
        return Optional.ofNullable(System.getenv("api.path"))
                .orElse((String) org.example.config.ApplicationProperties.loadPropertiesFile().get("api.path"));
    }

    public static String getEmail(){
        return Optional.ofNullable(System.getenv("email"))
                .orElse((String) org.example.config.ApplicationProperties.loadPropertiesFile().get("email"));
    }

    public static String getPassword(){
        return Optional.ofNullable(System.getenv("password"))
                .orElse((String) org.example.config.ApplicationProperties.loadPropertiesFile().get("password"));
    }

    public static String getProjectId(){
        return Optional.ofNullable(System.getenv("project.id"))
                .orElse((String) org.example.config.ApplicationProperties.loadPropertiesFile().get("project.id"));
    }

    public static String getUserIdToModify(){
        return Optional.ofNullable(System.getenv("user.id.to.modify"))
                .orElse((String) org.example.config.ApplicationProperties.loadPropertiesFile().get("user.id.to.modify"));
    }

    public static String getUpdateName(){
        return Optional.ofNullable(System.getenv("update.name"))
                .orElse((String) org.example.config.ApplicationProperties.loadPropertiesFile().get("update.name"));
    }

    public static String getUpdateJob(){
        return Optional.ofNullable(System.getenv("update.job"))
                .orElse((String) org.example.config.ApplicationProperties.loadPropertiesFile().get("update.job"));
    }

    public static String getExpectedToken(){
        return Optional.ofNullable(System.getenv("expected.token"))
                .orElse((String) org.example.config.ApplicationProperties.loadPropertiesFile().get("expected.token"));
    }

    public static String getExpectedUserIdCollections(){
        return Optional.ofNullable(System.getenv("expected.user.id.collections"))
                .orElse((String) org.example.config.ApplicationProperties.loadPropertiesFile().get("expected.user.id.collections"));
    }
}
