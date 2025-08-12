package stepDefinations;

import io.cucumber.java.en.*;
import pages.GetBookingByClassPage;

public class GetBookingByClassSteps {
    GetBookingByClassPage page = new GetBookingByClassPage();

    @Given("Enter the base URI and GET Booking By Class request")
    public void enter_get_booking_by_class() {
        page.executeGetByClassTest();
    }

    @When("Validate the GET by Class response")
    public void validate_get_by_class_response() {
    }

    @Then("Log the GET by Class results")
    public void log_get_by_class_results() {
    }
}