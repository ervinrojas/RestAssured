package org.example.model;

public class CreateLoginRequestBuilder {

    private LoginRequest createLoginRequest;

    private CreateLoginRequestBuilder(){
        createLoginRequest = new LoginRequest();
    }

    public static CreateLoginRequestBuilder aLogin(){
        return new CreateLoginRequestBuilder();
    }

    public CreateLoginRequestBuilder email(String email){
        this.createLoginRequest.setEmail(email);
        return this;
    }

    public CreateLoginRequestBuilder password(String password){
        this.createLoginRequest.setPassword(password);
        return this;
    }

    public LoginRequest build(){
        return createLoginRequest;
    }
}
