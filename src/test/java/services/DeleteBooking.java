package services;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.response.Response;

import java.net.MalformedURLException;
import java.net.URL;

public class DeleteBooking {
    private static final String BASE_URL = "https://restful-booker.herokuapp.com/booking/";
    private static final String COOKIE = "token=";
    private static final Header CONTENT_TYPE = new Header("Content-Type", "application/json");

    public Response delete(int id, String token) throws MalformedURLException {
        return RestAssured.given()
                .header(new Header("Cookie", COOKIE + token))
                .header(CONTENT_TYPE)
                .delete(new URL(BASE_URL + id));
    }
}
