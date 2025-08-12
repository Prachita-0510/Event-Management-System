package stepDefinations;

import io.cucumber.java.en.*;
import pages.DeleteBookingPage;

public class DeleteBookingSteps {
    DeleteBookingPage page = new DeleteBookingPage();

    @Given("Enter the base URI and DELETE Booking By ID request")
    public void enter_delete_booking_request() {
        page.executeDeleteBookingTest();
    }

    @When("Validate the DELETE response")
    public void validate_delete_response() {
        // Assertions inside test class
    }

    @Then("Log the DELETE results")
    public void log_delete_results() {
        // Logs inside test class
    }
}