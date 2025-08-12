package APIValidationTesting;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseTest.reusable;

import java.util.List;
import static io.restassured.RestAssured.given;

public class DELETEBookingById {
	
	reusable base = new reusable();

    @Test
    public void testDeleteBookingById() {
        int deletedId = 3101; // can also test with 3101

        // Perform DELETE request
        Response res = given()
                .header("Accept", "application/json")
                .delete("https://webapps.tekstac.com/TrainAPI/BookingService/deleteBookingById/" + deletedId);

        // Check status code is 200
        Assert.assertEquals(res.statusCode(), 200, "Status code is not 200");

        // Parse response as list of booking objects
        List<Integer> bookingIds = res.jsonPath().getList("bookingId");

        // Check response is an array
        Assert.assertTrue(bookingIds instanceof List, "Response is not an array");

        // Ensure deleted ID is not present
        Assert.assertFalse(bookingIds.contains(deletedId), "Deleted booking ID still present in response");
        
        System.out.println(res.getBody().asPrettyString());

    }

}
