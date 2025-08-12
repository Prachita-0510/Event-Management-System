package stepDefinations;

import io.cucumber.java.en.*;
import pages.PostAddBookingPage;

public class PostAddBookingSteps {
    PostAddBookingPage page = new PostAddBookingPage();

    @Given("Enter the base URI and POST Add Booking request")
    public void enter_post_add_booking() {
        page.executePostAddBookingTest();
    }

    @When("Validate the POST response")
    public void validate_post_response() {
    }

    @Then("Log the POST results")
    public void log_post_results() {
    }
}
