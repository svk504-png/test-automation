package services;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.response.Response;

import java.net.MalformedURLException;
import java.net.URL;

public class CreateBooking {
    private static final String BASE_URL = "https://restful-booker.herokuapp.com/booking";
    private static final Header CONTENT_TYPE = new Header("Content-Type", "application/json");
    private static final Header ACCEPT = new Header("Accept", "application/json");

    public Response create(String firstname, String lastname, int totalprice, boolean depositpaid, String checkin,
                           String checkout, String additionalneeds) throws MalformedURLException {
        return RestAssured.given()
                .header(CONTENT_TYPE)
                .header(ACCEPT)
                .body(createBody(firstname, lastname, totalprice, depositpaid, checkin, checkout, additionalneeds))
                .post(new URL(BASE_URL));
    }

    private String createBody(String firstname, String lastname, int totalprice, boolean depositpaid, String checkin,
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
