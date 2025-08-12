package APIValidationTesting;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseTest.reusable;

import java.util.List;
import java.util.Map;

public class GETViewBookingList {

    reusable base = new reusable();

    @Test
    public void testViewBookingList() {
        Response res = base.viewBookingList();

        // Validate status code
        Assert.assertEquals(res.getStatusCode(), 200, "Status code mismatch");

        // Parse JSON as a list of bookings
        List<Map<String, Object>> bookings = res.jsonPath().getList("$");
        Assert.assertTrue(bookings instanceof List, "Response is not a list");

        // If the booking list is not empty, validate structure
        if (!bookings.isEmpty()) {
            Map<String, Object> booking = bookings.get(0);

            Assert.assertTrue(booking.containsKey("bookingId"), "Missing bookingId");
            Assert.assertTrue(booking.containsKey("trainName"), "Missing trainName");

            Assert.assertTrue(booking.get("bookingId") instanceof Number, "bookingId is not a number");
            Assert.assertTrue(booking.get("trainName") instanceof String, "trainName is not a string");
        } else {
            System.out.println("Booking list is empty. No structure validation performed.");
        }
        
        System.out.println(res.getBody().asPrettyString());

    }
}
