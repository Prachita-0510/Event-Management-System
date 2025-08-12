package APIValidationTesting;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseTest.reusable;

public class GETViewBookingByClass {
	 reusable base = new reusable();

	    @Test
	    public void testViewBookingByClass() {
	        String trainClassName = "THIRDAC"; // Change to SLEEPER, SECONDAC, etc.
	        Response res = base.viewBookingByClass(trainClassName);

	        // Status code check
	        Assert.assertEquals(res.getStatusCode(), 200, "Status code mismatch");

	        // Extract response body as JSON Map
	        String actualTrainClass = res.jsonPath().getString("trainClass");

	        // Property existence check
	        Assert.assertTrue(res.jsonPath().getMap("").containsKey("trainClass"), "trainClass property is missing");

	        // Case-insensitive match for ANY train class
	        Assert.assertEquals(actualTrainClass.toUpperCase(), trainClassName.toUpperCase(), 
	                "Train class mismatch. Expected: " + trainClassName + ", Found: " + actualTrainClass);
	        
	        System.out.println(res.getBody().asPrettyString());

	    }

}
