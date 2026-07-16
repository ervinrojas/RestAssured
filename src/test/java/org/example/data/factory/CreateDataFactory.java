package org.example.data.factory;

import com.github.javafaker.Faker;
import org.example.model.LoginRequest;
import org.example.config.ConfVariables;

import static org.example.model.CreateLoginRequestBuilder.aLogin;

public class CreateDataFactory {
    private static final Faker faker = new Faker();
    private static final String DEFAUlT_USERNAME = ConfVariables.getEmail();

    public static LoginRequest missingAllInformation(){
        return aLogin()
                .email("")
                .password("")
                .build();
    }

    public static LoginRequest nullInformation(){
        return aLogin()
                .email(null)
                .password(null)
                .build();
    }

    public static LoginRequest validUser(){
        return aLogin()
                .email(DEFAUlT_USERNAME)
                .password(faker.internet().password())
                .build();
    }

    public static LoginRequest userWithInvalidEmail(){
        return aLogin()
                .email(faker.internet().emailAddress())
                .password(faker.internet().password())
                .build();
    }
}
