package org.example.runners;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.apache.http.HttpStatus;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.model.LoginRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static io.restassured.path.json.JsonPath.from;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import org.example.model.User;
import org.example.model.LoginResponse;

public class ReqResTest {

    private static final Logger logger = LogManager.getLogger(ReqResTest.class);

    @BeforeEach
    public void setup(){
        logger.info("Iniciando la configuración");
        RestAssured.baseURI = "https://reqres.in";
        RestAssured.basePath = "/api/";

        String miApiKey = "pub_227d0edcee831907b48de09e81ccf1aaa4ff631db0a98722ea3908d954506602";

        RequestSpecification reqSpec = new RequestSpecBuilder()
                .addHeader("x-api-key", miApiKey)
                .addFilter(RequestLoggingFilter.logRequestTo(System.out))
                .addFilter(ResponseLoggingFilter.logResponseTo(System.out))
                .build();

    RestAssured.requestSpecification = reqSpec;
        logger.info("Configuración exitosa");

    }

    @Test
    public void loginTest(){

        String response = given()
                .contentType(ContentType.JSON)
                .body("{\n" +
                        "  \"email\": \"user@example.com\",\n" +
                        "  \"project_id\": 36346" +
                        "}")
                .post("login")
                .then()
                .extract()
                .asString();
    }

    @Test
    public void getUsers(){

                given()
                        .when()
                .get("users")
                .then()
                .statusCode(200)
                .body("page", equalTo(1));
    }

    @Test
    public void listCollections(){

        given()
                .get("collections/qa/records?project_id=36346")
                .then()
                .statusCode(200)
                .body("user_id", equalTo(129943));
    }

    @Test
    public void deleteRecord(){
        given()
                .delete("users/2")
                .then()
                .statusCode(HttpStatus.SC_NO_CONTENT);
    }

    @Test
    public void updateRecord(){
        String update = given()
                .contentType(ContentType.JSON)
                .when()
                .body("{\"name\": \"morpheus\", \"job\": \"zion resident\"}")
                .put("users/2")
                .then()
                .statusCode(HttpStatus.SC_OK)
                .extract()
                .jsonPath().getString("name");
        assertThat(update, equalTo("morpheus"));

    }

    @Test
    public void getAllRecordTest(){
        Response response = given()
                .get("unknown");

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
                .get("users?page=2")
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
        String response = given()
                .contentType(ContentType.JSON)
                .body("{\"email\": \"eve.holt@reqres.in\", \"password\": \"pistol\"}")
                .when()
                .post("register")
                .then().extract().body().asString();

        User user = from(response).getObject("", User.class);
        System.out.println(user.getId());
        System.out.println(user.getToken());
        System.out.println(user.getMeta());

    }

    @Test
    public void loginRequest(){
        LoginRequest user = new LoginRequest();
                user.setEmail("eve.holt@reqres.in");
                user.setPassword("pistol");

                LoginResponse userResponse =
                        given()
                                .when()
                                .contentType(ContentType.JSON)
                                .body(user)
                                .post("login")
                                .then()
                                .statusCode(200)
                                .contentType(equalTo("application/json; charset=utf-8"))
                                .extract().body()
                                .as(LoginResponse.class);

                assertThat(userResponse.getToken(), equalTo("QpwL5tke4Pnpja7X4"));
    }
}
