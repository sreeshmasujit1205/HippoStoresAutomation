package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {
	
	private static ExtentReports extent;//Stores our Extent Report object.
	
	public static ExtentReports getExtentReport() {
		
		if(extent == null) {
			
			//Creates the report only once. If it already exists, it does not create it again.
			//Decides where the HTML report should be created.
			ExtentSparkReporter sparkReporter= new ExtentSparkReporter("reports/ExtentReport.html");
			
			sparkReporter.config().setDocumentTitle("Automation Test Report");//name shown on the Chrome tab.
			
			sparkReporter.config().setReportName("Automation Test Results");//name displayed inside the report.
			
			extent = new ExtentReports();
			
			extent.attachReporter(sparkReporter);
			
			//Connects the HTML reporter to Extent Reports.
			
			 extent.setSystemInfo("Tester", "Sreeshma");
	         extent.setSystemInfo("Browser", "Chrome");
			
			
		}
		return extent;
		
		
		
		
		
	}

}
