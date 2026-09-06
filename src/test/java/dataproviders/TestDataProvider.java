package dataproviders;

import org.testng.annotations.DataProvider;

import utilities.ExcelReader;

public class TestDataProvider {
	
	
	@DataProvider(name="loginData")
	public Object[][] getLoginData()
	{
		
		String filePath="src/test/resources/testdata/LoginData.xlsx";
		
		String sheetname="LoginData";
		
		Object[][] data= ExcelReader.getData(filePath, sheetname);
		
		return data;
		
		}
	
	@DataProvider(name = "validLoginData")
	public Object[][] getValidLoginData() {

	    String filePath =
	            "src/test/resources/testdata/LoginData.xlsx";

	    String sheetName = "ValidLoginData";

	    return ExcelReader.getData(filePath, sheetName);
	}
	
	@DataProvider(name = "registrationData")
    public Object[][] getRegistrationData() {

        String filePath =
                "src/test/resources/testdata/LoginData.xlsx";

        String sheetName = "RegistrationData";

        return ExcelReader.getData(filePath, sheetName);
    }
	
	
	
	
}
