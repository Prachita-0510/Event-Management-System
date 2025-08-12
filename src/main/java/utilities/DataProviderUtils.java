package utilities;

import org.testng.annotations.DataProvider;

public class DataProviderUtils {

    @DataProvider(name = "bookingData")
    public Object[][] getBookingData() {
        String filePath = "src/test/resources/TestData/ValidBookingData.xlsx";
        String sheetName = "Sheet1";
        return ExcelUtils.getExcelData(filePath, sheetName);
    }


    @DataProvider(name = "invalidBookingData")
    public Object[][] getInvalidBookingData() {
        String filePath = "src/test/resources/TestData/InvalidBookingData.xlsx";
        String sheetName = "Sheet1";
        return ExcelUtils.getExcelData(filePath, sheetName);
    }

}
