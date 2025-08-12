package pages;

import APIValidationTesting.POSTAddBookingValidationTest;

public class PostAddBookingValidationPage {
    public void executePostAddBookingValidationTest() {
        POSTAddBookingValidationTest testObj = new POSTAddBookingValidationTest();
        testObj.addBookingInvalidDataTest("", "32/13/2022", "Delhi", "Kolkata", "-1",
                "T1", "", "", "");
    }
}
