package pages;

import APIValidationTesting.POSTAddBookingTest;

public class PostAddBookingPage {
    public void executePostAddBookingTest() {
        POSTAddBookingTest testObj = new POSTAddBookingTest();
        // Provide dummy data here or via data provider adjustments
        testObj.addBookingTest("101", "05/02/2022", "Delhi", "Kolkata", "4",
                "RajdhaniExpress", "Priya", "FirstAC", "GENERAL");
    }
}
