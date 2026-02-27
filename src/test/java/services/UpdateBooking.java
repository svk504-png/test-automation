package services;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.response.Response;

import java.net.MalformedURLException;
import java.net.URL;

public class UpdateBooking {
    private static final String BASE_URL = "https://restful-booker.herokuapp.com/booking/";
    private static final Header CONTENT_TYPE = new Header("Content-Type", "application/json");
    private static final Header ACCEPT = new Header("Accept", "application/json");
    private static final String COOKIE = "token=";


    public Response update(String token, int id, String firstname, String lastname, int totalprice, boolean depositpaid, String checkin,
                           String checkout, String additionalneeds) throws MalformedURLException {
        return RestAssured.given()
                .header(new Header("Cookie", COOKIE + token))
                .header(CONTENT_TYPE)
                .header(ACCEPT)
                .body(updateBody(firstname, lastname, totalprice, depositpaid, checkin, checkout, additionalneeds))
                .put(new URL(BASE_URL + id));
                //.post(new URL(BASE_URL + id));
    }

    private String updateBody(String firstname, String lastname, int totalprice, boolean depositpaid, String checkin,
                              String checkout, String additionalneeds) {
        String body = String.format("{" +
                "\"firstname\": \"%s\"," +
                "\"lastname\": \"%s\"," +
                "\"totalprice\": %s," +
                "\"depositpaid\": %s," +
                "\"bookingdates\": " +
                "{" +
                "\"checkin\": \"%s\"," +
                "\"checkout\": \"%s\"" +
                "}," +
                "\"additionalneeds\": \"%s\"" +
                "}", firstname, lastname, totalprice, depositpaid, checkin, checkout, additionalneeds);
        System.out.println(body);
        return body;
    }
}
