package Meetings.TestComponent;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import Meetings.resources.ExtentReportNg;

public class Listeners extends TestBase implements ITestListener {
	
	ExtentReports extent = ExtentReportNg.getReportObject();
	ExtentTest test;
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal();
	@Override		
	public void onTestStart(ITestResult result) {					
	        // TODO Auto-generated method stub	
		test =extent.createTest(result.getMethod().getMethodName());
		extentTest.set(test);
	        		
	}
	
    @Override		
    public void onTestSuccess(ITestResult result) {					
        // TODO Auto-generated method stub				
        		
    	extentTest.get().log(Status.PASS, "passed");
    }
    @Override		
	public void onTestFailure(ITestResult result) {					
	        // TODO Auto-generated method stub				
    	  		
    	extentTest.get().fail(result.getThrowable());
    	try {
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (IllegalArgumentException | IllegalAccessException | NoSuchFieldException | SecurityException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
    	
    	String filepath = null;
		try {
			filepath = Screenshot(result.getMethod().getMethodName(), driver);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		extentTest.get().addScreenCaptureFromPath(filepath,result.getMethod().getMethodName() );
	}	

    @Override		
    public void onFinish(ITestContext context) {					
        // TODO Auto-generated method stub	
    	extent.flush();
        		
    }
    public void onTestFailedButWithinSuccessPercentage(ITestResult arg0) {					
        // TODO Auto-generated method stub				
        		
    }		

    @Override		
    public void onTestSkipped(ITestResult arg0) {					
        // TODO Auto-generated method stub				
        		
    }		


}
