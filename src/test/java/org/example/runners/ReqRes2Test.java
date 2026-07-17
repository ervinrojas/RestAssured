package org.example.runners;

import org.example.data.factory.CreateDataFactory;
import io.restassured.http.ContentType;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import org.example.model.LoginRequest;
import org.apache.http.HttpStatus;
import org.hamcrest.MatcherAssert;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static io.restassured.path.json.JsonPath.from;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.example.model.CreateLoginRequestBuilder.aLogin;
import org.example.config.ConfVariables;
import org.example.setup.BaseTest;
import org.example.model.User;
import org.example.model.LoginResponse;

public class ReqRes2Test extends BaseTest {

    private static final String LOGIN_ENDPOINT = "login";
    private static final String USERS_ENDPOINT = "users";
    private static final String REGISTER_ENDPOINT = "register";
    private static final String UNKNOWN_ENDPOINT = "unknown";
    private static final String COLLECTIONS_ENDPOINT = "collections";

    @Test
    public void loginTest(){
        Map<String, Object> body = new HashMap<>();
        body.put("email", ConfVariables.getEmail());
        body.put("password", ConfVariables.getPassword());
        given()
                .body(body)
                .post(LOGIN_ENDPOINT)
                .then()
                .statusCode(200);
    }

    @Test
    public void getUsers(){
        given()
                .when()
                .get(USERS_ENDPOINT)
                .then()
                .statusCode(200)
                .body("page", equalTo(1));
    }

    @Test
    public void listCollections(){
        given()
                .queryParam("project_id", ConfVariables.getProjectId())
                .get(COLLECTIONS_ENDPOINT)
                .then()
                .statusCode(200)
                .body("data[0].user_id", equalTo(Integer.valueOf(ConfVariables.getExpectedUserIdCollections())));
    }

    @Test
    public void deleteRecord(){
        given()
                .pathParam("id", ConfVariables.getUserIdToModify())
                .delete(USERS_ENDPOINT + "/{id}")
                .then()
                .statusCode(HttpStatus.SC_NO_CONTENT);
    }

    @Test
    public void updateRecord(){
        Map<String, String> body = new HashMap<>();
        body.put("name", ConfVariables.getUpdateName());
        body.put("job", ConfVariables.getUpdateJob());

        String update = given()
                .pathParam("id", ConfVariables.getUserIdToModify())
                .body(body)
                .put(USERS_ENDPOINT + "/{id}")
                .then()
                .statusCode(HttpStatus.SC_OK)
                .extract()
                .jsonPath().getString("name");
        MatcherAssert.assertThat(update, equalTo(ConfVariables.getUpdateName()));
    }

    @Test
    public void getAllRecordTest(){
        Response response = given()
                .get(UNKNOWN_ENDPOINT);

        Headers headers = response.getHeaders();
        int statusCode = response.getStatusCode();
        String body = response.getBody().asString();
        String contentType = response.getContentType();

        assertThat(statusCode, equalTo(HttpStatus.SC_OK));
        System.out.println("body: "+body);
        System.out.println("Content Type: "+ contentType);
        System.out.println("Headers: "+ headers.toString());
        System.out.println("****************************");
        System.out.println(headers.get("Content-Type"));
        System.out.println(headers.get("Transfer-Encoding"));
    }

    @Test
    public void getAllUserTest(){
        String response = given()
                .get(USERS_ENDPOINT+"?page=2")
        .then().extract().body().asString();

        int page = from(response).get("page");
        int totalPages = from(response).get("total_pages");
        int idFirstUser = from(response).get("data[0].id");

        System.out.println("page: "+ page);
        System.out.println("Total pages: "+ totalPages);
        System.out.println("Id first user: "+idFirstUser);

        List<Map> userWithIdGreaterthat10 = from(response).get("data.findAll { user -> user.id > 10}");
        String email = userWithIdGreaterthat10.get(0).get("email").toString();

        List<Map> user = from(response).get("data.findAll {user -> user.id > 10 && user.last_name == 'Howell'}");
        int id = Integer.valueOf(user.get(0).get("id").toString());
    }

    @Test
    public void createlUserTest(){
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("email", ConfVariables.getEmail());
        requestBody.put("password", ConfVariables.getPassword());
        String response = given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post(REGISTER_ENDPOINT)
                .then().extract().body().asString();

        User user = from(response).getObject("", User.class);
        System.out.println(user.getId());
        System.out.println(user.getToken());
    }

    @Test
    @DisplayName("Success Login with valid credentials")
    public void loginRequest(){
        LoginRequest user = aLogin()
                .email(ConfVariables.getEmail())
                .password(ConfVariables.getPassword())
                .build();

                LoginResponse userResponse =
                        given()
                                .when()
                                .contentType(ContentType.JSON)
                                .body(user)
                                .post(LOGIN_ENDPOINT)
                                .then()
                                .statusCode(200)
                                .contentType(equalTo("application/json; charset=utf-8"))
                                .extract().body()
                                .as(LoginResponse.class);

                MatcherAssert.assertThat(userResponse.getToken(), equalTo(ConfVariables.getExpectedToken()));
    }

    @Test
    @DisplayName("Failure Login without email and password")
    public void loginWithMissingInformation(){
        LoginRequest userMissingInfo = CreateDataFactory.missingAllInformation();
                given()
                        .when()
                        .body(userMissingInfo)
                        .post(LOGIN_ENDPOINT)
                        .then()
                        .statusCode(400)
                        .contentType(equalTo("application/json; charset=utf-8"));
    }

    @Test
    @DisplayName("Failure Login user with invalid email")
    public void loginWithInvalidEmail(){
        LoginRequest userWithInvalidEmail = CreateDataFactory.userWithInvalidEmail();
                given()
                        .when()
                        .body(userWithInvalidEmail)
                        .post(LOGIN_ENDPOINT)
                        .then()
                        .statusCode(400)
                        .contentType(equalTo("application/json; charset=utf-8"));
    }

    @Test
    @DisplayName("Failure Login email and password null")
    public void loginWithNullInformation(){
        LoginRequest userNullInfo = CreateDataFactory.missingAllInformation();
                given()
                        .when()
                        .body(userNullInfo)
                        .post(LOGIN_ENDPOINT)
                        .then()
                        .statusCode(400)
                        .contentType(equalTo("application/json; charset=utf-8"));
    }
}
