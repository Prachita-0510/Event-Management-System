package APIValidationTesting;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseTest.reusable;

public class GETViewBookingById {

    reusable base = new reusable();

    @Test
    public void testViewBookingById() {
        int bookingId = 1001; 
        Response res = base.viewBookingById(bookingId);

        // Status code check
        Assert.assertEquals(res.getStatusCode(), 200, "Status code mismatch");

        // Extract response body as JSON
        int actualBookingId = res.jsonPath().getInt("bookingId");

        // Property existence check
        Assert.assertTrue(res.jsonPath().getMap("").containsKey("bookingId"), "bookingId property is missing");

        // Value check
        Assert.assertEquals(actualBookingId, bookingId, "Booking ID mismatch");
        
        System.out.println(res.getBody().asPrettyString());

    }
}
