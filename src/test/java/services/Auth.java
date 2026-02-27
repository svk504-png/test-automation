package services;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.response.Response;

import java.net.MalformedURLException;
import java.net.URL;

public class Auth {
    private static final String BASE_URL = "https://restful-booker.herokuapp.com/auth";
    private static final Header CONTENT_TYPE = new Header("Content-Type", "application/json");

    public Response create() throws MalformedURLException {
        return RestAssured.given()
                .header(CONTENT_TYPE)
                .body(createBody())
                .post(new URL(BASE_URL));
    }

    private String createBody() {
        String body = "{\"username\" : \"admin\", \"password\" : \"password123\"}";
        System.out.println(body);
        return body;

    }
}
