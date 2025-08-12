package stepDefinations;

import io.cucumber.java.en.*;
import pages.GetBookingByIdPage;

public class GetBookingByIdSteps {
    GetBookingByIdPage page = new GetBookingByIdPage();

    @Given("Enter the base URI and GET Booking By ID request")
    public void enter_get_booking_by_id() {
        page.executeGetByIdTest();
    }

    @When("Validate the GET by ID response")
    public void validate_get_by_id_response() {
    }

    @Then("Log the GET by ID results")
    public void log_get_by_id_results() {
    }
}