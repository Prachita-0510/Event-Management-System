package APIValidationTesting;

import BaseTest.reusable;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import utilities.DataProviderUtils;

public class POSTAddBookingTest {

    reusable api = new reusable();

    @Test(dataProvider = "bookingData", dataProviderClass = DataProviderUtils.class)
    public void addBookingTest(String bookingId, String bookingDate, String departCity, String arrivalCity,
                                String passengerCount, String trainName, String passengerName,
                                String trainClass, String ticketType) {

        Response res = api.addBooking(
                bookingId, bookingDate, departCity, arrivalCity,
                passengerCount, trainName, passengerName, trainClass, ticketType
        );

        // Validate response
        Assert.assertEquals(res.getStatusCode(), 200, "Booking API failed for ID: " + bookingId);

        // Optional content check
        Assert.assertTrue(res.asString().contains(passengerName),
                "Passenger name not found in response for ID: " + bookingId);

        System.out.println("Booking added for ID: " + bookingId);
        System.out.println(res.asPrettyString());
    }
}
