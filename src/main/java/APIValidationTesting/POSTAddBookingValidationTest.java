package APIValidationTesting;

import BaseTest.reusable;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import utilities.DataProviderUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class POSTAddBookingValidationTest {

    reusable api = new reusable();

    @Test(dataProvider = "invalidBookingData", dataProviderClass = DataProviderUtils.class)
    public void addBookingInvalidDataTest(String bookingId, String bookingDate, String departCity, String arrivalCity,
                                          String passengerCount, String trainName, String passengerName,
                                          String trainClass, String ticketType) {

        Response res = api.addBooking(
                bookingId, bookingDate, departCity, arrivalCity,
                passengerCount, trainName, passengerName, trainClass, ticketType
        );

        // Check if our input data is invalid based on business rules
        boolean invalidData = isInvalidData(bookingId, bookingDate, departCity, arrivalCity,
                                            passengerCount, trainName, passengerName, trainClass, ticketType);

        if (invalidData) {
            // Expect API to reject invalid input
            Assert.assertTrue(res.getStatusCode() == 400 || res.getStatusCode() == 422,
                    "Expected error for invalid data but got status: " + res.getStatusCode());
        } else {
            // If data turns out valid, API should accept it
            Assert.assertEquals(res.getStatusCode(), 200, "Expected success for valid data");
        }

        System.out.println("Booking ID: " + bookingId + " | Status: " + res.getStatusCode());
        System.out.println(res.asPrettyString());
    }

    // ✅ Check invalid data conditions
    private boolean isInvalidData(String bookingId, String bookingDate, String departCity, String arrivalCity,
                                  String passengerCount, String trainName, String passengerName,
                                  String trainClass, String ticketType) {

        // Empty field check
        if (isNullOrEmpty(bookingId) || isNullOrEmpty(bookingDate) || isNullOrEmpty(departCity)
                || isNullOrEmpty(arrivalCity) || isNullOrEmpty(passengerCount)
                || isNullOrEmpty(trainName) || isNullOrEmpty(passengerName)
                || isNullOrEmpty(trainClass) || isNullOrEmpty(ticketType)) {
            return true;
        }

        // Invalid date format check
        if (!isValidDateFormat(bookingDate)) {
            return true;
        }
//
        // Passenger count negative check
        try {
            int count = (int) Double.parseDouble(passengerCount);
            if (count < 0) return true;
        } catch (NumberFormatException e) {
            return true; // not a number
        }
//
        return false; // data is valid
    }

    private boolean isNullOrEmpty(String value) {
        return value == null || value.trim().isEmpty() || value.equalsIgnoreCase("null");
    }

    private boolean isValidDateFormat(String date) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);
        try {
            sdf.parse(date);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }
}