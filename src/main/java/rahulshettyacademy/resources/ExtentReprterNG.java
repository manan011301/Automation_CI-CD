package rahulshettyacademy.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReprterNG {
	
	
	public static ExtentReports getReportObject() {
		//we make this method static so that we can call it anywhere without creating object
		
		String path = System.getProperty("user.dir")+"\\reports\\index.html"; 
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("Web Automation Results"); 
		reporter.config().setDocumentTitle("Test Results"); 
		ExtentReports extent = new ExtentReports(); 
		extent.attachReporter(reporter); 
		extent.setSystemInfo("Tester", "Manan"); 
		return extent;
	}

}
