package pages;

import APIValidationTesting.DELETEBookingById;

public class DeleteBookingPage {
    public void executeDeleteBookingTest() {
        DELETEBookingById testObj = new DELETEBookingById();
        testObj.testDeleteBookingById();
    }
}
