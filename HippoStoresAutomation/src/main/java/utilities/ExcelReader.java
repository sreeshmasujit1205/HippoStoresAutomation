package utilities;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {
	
	
	public static Object[][] getData(String filePath, String sheetName){
		
		Object [][] data=null;
		try {
			
			
			FileInputStream fis= new FileInputStream(filePath);
			XSSFWorkbook workbook= new XSSFWorkbook(fis);
			XSSFSheet sheet=workbook.getSheet(sheetName);
			
			int rowCount=sheet.getLastRowNum();
			
			int columnCount=sheet.getRow(0).getLastCellNum();
			
			data=new Object[rowCount][columnCount];
			
			for(int row=1; row<=rowCount;row++) {
				
				
				for(int column=0; column<columnCount;column++) {
					
					
					data[row-1][column]=sheet.getRow(row).getCell(column).toString();
					
					
			}
				
		}
			
			workbook.close();
			fis.close();
			
			
			
			
		}catch(Exception e) {
			
			
			 e.printStackTrace();
			
			
		}
		
		return data;
		
		
		
		
		
		
		
		
	}

}
