package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportUtility {
	
	public static final ExtentReports  extentReports = new ExtentReports();//static instance of extentReports that 
	//can be shared across the application
	
	public synchronized static ExtentReports createExtentReports() { // static method and return type ExtentReports class
		ExtentSparkReporter reporter = new ExtentSparkReporter("./extent-reports/extent-report.html");//./ to fetch the local directory of the project,folder and give file 
		reporter.config().setReportName("7rmart supermarket");
		extentReports.attachReporter(reporter); // reporter - object name of extentsparkreporter
		
		extentReports.setSystemInfo("Organization", "Obsqura");
		extentReports.setSystemInfo("Name", "Saranya"); //provides context of the report
		return extentReports;
	}

}
