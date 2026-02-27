import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import services.*;

import java.net.MalformedURLException;

import static org.junit.jupiter.api.Assertions.*;

public class BookingTest {
    private static final String FIRSTNAME = "Лев";
    private static final String LASTNAME = "Быстров";
    private static final int TOTALPRICE = 2000;
    private static final boolean DEPOSITPAID = true;
    private static final String CHECKIN = "2026-01-01";
    private static final String CHECKOUT = "2026-02-01";
    private static final String ADDITIONALNEEDS = "Завтрак";


    private CreateBooking createBooking;
    private GetBooking getBooking;
    private UpdateBooking updateBooking;
    private DeleteBooking deleteBooking;
    private Auth auth;

    @BeforeEach
    public void init() {
        createBooking = new CreateBooking();
        getBooking = new GetBooking();
        updateBooking = new UpdateBooking();
        deleteBooking = new DeleteBooking();
        auth = new Auth();
    }

    @Test
    public void when_createBooking_should_returnSuccess() throws MalformedURLException {
        Response response = createBooking.create(FIRSTNAME, LASTNAME, TOTALPRICE, DEPOSITPAID, CHECKIN, CHECKOUT, ADDITIONALNEEDS);
        assertEquals(200, response.getStatusCode());

        ResponseBody responseBody = response.getBody();
        assertTrue(responseBody.path("booking") != null);
        assertEquals(responseBody.path("booking.firstname"), FIRSTNAME);
        assertEquals(responseBody.path("booking.lastname"), LASTNAME);
        assertEquals((Integer) responseBody.path("booking.totalprice"), TOTALPRICE);
        assertEquals(responseBody.path("booking.depositpaid"), DEPOSITPAID);
        assertEquals(responseBody.path("booking.bookingdates.checkin"), CHECKIN);
        assertEquals(responseBody.path("booking.bookingdates.checkout"), CHECKOUT);
        assertEquals(responseBody.path("booking.additionalneeds"), ADDITIONALNEEDS);
    }

    @Test
    public void when_getBooking_should_returnSuccess() throws MalformedURLException {
        Response response = createBooking.create(FIRSTNAME, LASTNAME, TOTALPRICE, DEPOSITPAID, CHECKIN, CHECKOUT, ADDITIONALNEEDS);
        ResponseBody responseBody = response.getBody();
        int id = responseBody.path("bookingid");

        Response getResponse = getBooking.get(id);
        assertEquals(200, getResponse.getStatusCode());

        ResponseBody getResponseBody = getResponse.getBody();
        assertEquals(getResponseBody.path("firstname"), FIRSTNAME);
        assertEquals(getResponseBody.path("lastname"), LASTNAME);
        assertEquals(getResponseBody.path("totalprice"), Integer.valueOf(TOTALPRICE));
        assertEquals(getResponseBody.path("depositpaid"), DEPOSITPAID);
        assertEquals(getResponseBody.path("bookingdates.checkin"), CHECKIN);
        assertEquals(getResponseBody.path("bookingdates.checkout"), CHECKOUT);
        assertEquals(getResponseBody.path("additionalneeds"), ADDITIONALNEEDS);
    }

    @Test
    public void when_updateBooking_should_returnSuccess() throws MalformedURLException {
        Response response = createBooking.create(FIRSTNAME, LASTNAME, TOTALPRICE, DEPOSITPAID, CHECKIN, CHECKOUT, ADDITIONALNEEDS);
        ResponseBody responseBody = response.getBody();
        int id = responseBody.path("bookingid");

        String updatedFirstName = "Василий";
        String updatedLastName = "Кошкин";
        Integer updatedPrice = 500;
        Boolean updatedDepositPaid = false;
        String updatedCheckIn = "2026-01-02";
        String updatedCheckOut = "2026-03-03";
        String updatedAdditionalNeeds = "ужин";

        Response authResponse = auth.create();
        ResponseBody authResponseBody = authResponse.getBody();
        String token = authResponseBody.path("token");

        Response updateResponse = updateBooking.update(token, id, updatedFirstName, updatedLastName, updatedPrice,
                updatedDepositPaid, updatedCheckIn, updatedCheckOut, updatedAdditionalNeeds);
        assertEquals(200, updateResponse.getStatusCode());

        assertEquals(updateResponse.path("firstname"), updatedFirstName);
        assertEquals(updateResponse.path("lastname"), updatedLastName);
        assertEquals(updateResponse.path("totalprice"), updatedPrice);
        assertEquals(updateResponse.path("depositpaid"), updatedDepositPaid);
        assertEquals(updateResponse.path("bookingdates.checkin"), updatedCheckIn);
        assertEquals(updateResponse.path("bookingdates.checkout"), updatedCheckOut);
        assertEquals(updateResponse.path("additionalneeds"), updatedAdditionalNeeds);
    }

    @Test
    public void when_deleteBooking_should_returnSuccess() throws MalformedURLException {
        Response response = createBooking.create(FIRSTNAME, LASTNAME, TOTALPRICE, DEPOSITPAID, CHECKIN, CHECKOUT, ADDITIONALNEEDS);
        ResponseBody responseBody = response.getBody();
        int id = responseBody.path("bookingid");

        Response authResponse = auth.create();
        ResponseBody authResponseBody = authResponse.getBody();
        String token = authResponseBody.path("token");

        Response deleteResponse = deleteBooking.delete(id, token);
        assertEquals(201, deleteResponse.getStatusCode());

        //проверка, что брони больше нет
        //ожидается код 404 Not Found
        Response getResponse = getBooking.get(id);
        assertEquals(404,getResponse.getStatusCode());
    }
}
