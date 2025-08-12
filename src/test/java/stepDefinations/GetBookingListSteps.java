package stepDefinations;

import io.cucumber.java.en.*;
import pages.GetBookingListPage;

public class GetBookingListSteps {
    GetBookingListPage page = new GetBookingListPage();

    @Given("Enter the base URI and GET Booking List request")
    public void enter_get_booking_list() {
        page.executeGetBookingListTest();
    }

    @When("Validate the GET List response")
    public void validate_get_list_response() {
    }

    @Then("Log the GET List results")
    public void log_get_list_results() {
    }
}