package Meetings.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public  class ExtentReportNg {
	
	public static ExtentReports getReportObject()
	{
		String path = System.getProperty("user.dir")+"//reports//index.html";
		ExtentSparkReporter reporter  = new ExtentSparkReporter(path);
		reporter.config().setDocumentTitle("Testing report");
		reporter.config().setReportName("Report");
		
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Tester", "Nishchitha");
		return extent ;
		
		
	}
}
