package services;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.response.Response;

import java.net.MalformedURLException;
import java.net.URL;

public class GetBooking {
    private static final String BASE_URL = "https://restful-booker.herokuapp.com/booking/";
    private static final Header ACCEPT = new Header("Accept", "application/json");

    public Response get(int id) throws MalformedURLException {
        return RestAssured.given()
                .header(ACCEPT)
                .get(new URL(BASE_URL + id));
    }
}
