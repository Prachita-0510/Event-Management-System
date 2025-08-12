package stepDefinations;

import io.cucumber.java.en.*;
import pages.PostAddBookingValidationPage;

public class PostAddBookingValidationSteps {
    PostAddBookingValidationPage page = new PostAddBookingValidationPage();

    @Given("Enter the base URI and POST Add Booking Validation request")
    public void enter_post_add_booking_validation() {
        page.executePostAddBookingValidationTest();
    }

    @When("Validate the POST Validation response")
    public void validate_post_validation_response() {
    }

    @Then("Log the POST Validation results")
    public void log_post_validation_results() {
    }
}
