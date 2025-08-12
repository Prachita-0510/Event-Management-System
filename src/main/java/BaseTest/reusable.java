package BaseTest;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

public class reusable {
	
	static {
        //  base URI
        RestAssured.baseURI = "https://webapps.tekstac.com/TrainAPI/BookingService";
    }
	
    // Add Booking
    public Response addBooking(String bookingId, String bookingDate, String departCity, String arrivalCity,
                               String passengerCount, String trainName, String passengerName,
                               String trainClass, String ticketType) {
    	 bookingId = bookingId.contains(".") ? bookingId.replaceAll("\\.0$", "") : bookingId;
    	 passengerCount = passengerCount.contains(".") ? passengerCount.replaceAll("\\.0$", "") : passengerCount;
    	
        return given()
                .header("Accept", "application/json")
                .header("Content-Type", "application/x-www-form-urlencoded")
                .formParam("bookingId", String.valueOf((int)Double.parseDouble(bookingId)))
                .formParam("bookingDate", bookingDate)
                .formParam("departCity", departCity)
                .formParam("arrivalCity", arrivalCity)
                .formParam("passengerCount", passengerCount)
                .formParam("trainName", trainName)
                .formParam("passengerName", passengerName)
                .formParam("trainClass", trainClass)
                .formParam("ticketType", ticketType)
                .log().all()
                .when()
                .post("/addBooking");
    }

    // View Booking By List
    public Response viewBookingList() {
        return given()
                .header("Accept", "application/json")
                .when()
                .get("/viewBookingList");
    }

    // View booking By Id
    public Response viewBookingById(int bookingId) {
        return given()
                .header("Accept", "application/json")
                .pathParam("bookingId", bookingId)
                .when()
                .get("/viewBookingById/{bookingId}");
    }

    // View Booking By Train Class
    public Response viewBookingByClass(String trainClassName) {
        return given()
                .header("Accept", "application/json")
                .queryParam("trainClass", trainClassName)
                .when()
                .get("/viewBookingByClass");
    }

    // Delete Booking By ID
    public Response deleteBookingById(String bookingId) {
        return given()
                .header("Accept", "application/json")
                .pathParam("bookingId", bookingId)
                .when()
                .delete("/deleteBookingById/{bookingId}");
    }

}
