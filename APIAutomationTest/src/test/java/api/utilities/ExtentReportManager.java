package api.utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import org.testng.ITestContext; 
import org.testng.ITestListener; 
import org.testng.ITestResult;

public class ExtentReportManager implements ITestListener {
	
	//private static ExtentReports extent = ExtentManager.getExtent(); 
	//private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
	//private static ExtentSparkReporter reporter;
	private static ExtentReports extent;
	//private static ExtentTest test;
	public static String reportPath;
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
	//public static WebDriver driver;
	
	
	public void onStart(ITestContext testContext) 
	{ 
		String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
	
		reportPath = "reports/Test-Report_"+timestamp+".html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);
		
		reporter.config().setDocumentTitle("API Automation Test Report");
		reporter.config().setReportName("Test Execution Report");
		
		extent = new ExtentReports();
		extent.attachReporter(reporter);
		}
	
	public void onTestStart(ITestResult result) 
	{ 
		ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName()); 
		test.set(extentTest);
	}
		 
	
//	public void onTestSuccess(ITestResult result) 
//	{ 
//		test.get().pass("Test passed");
////		test=extent.createTest(result.getName()) ;
////		test.assignCategory(result.getMethod().getGroups());
////		test.createNode(result.getName());
////		test.log(Status.PASS, "Test Passed");
//	}
		
	public void onTestFailure(ITestResult result) {
	    Object testClass = result.getInstance();
	    WebDriver driver = ((EncodeBase64) testClass).getDriver();

	    if (driver != null) {
	        String screenshotPath = ReportUtils.captureScreenshot(driver, result.getMethod().getMethodName());
	        Throwable throwable = result.getThrowable(); 
	        String[] lines = throwable.toString().split("\n"); 
	     	test.get().fail(lines[0], 
	        MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());// only first line
	        
	    } else {
	        test.get().fail("Driver was null, screenshot not captured");
	    }
	}


	
	public void onTestSkipped(ITestResult result) 
	{ 
		test.get().skip(result.getThrowable());
//		test=extent.createTest(result.getName()) ;
//		test.assignCategory(result.getMethod().getGroups());
//		test.createNode(result.getName());
//		test.log(Status.SKIP, "Test Skipped");
//		test.log(Status.SKIP,result.getThrowable().getMessage()); 
	}
	
    public void onFinish(ITestContext context) 
    { 
    	extent.flush(); 
    }
    
    public static void logStep(String message) { test.get().pass(message); }
	
	
//	private static ExtentSparkReporter reporter;
//	private static ExtentReports extent;
//	private static ExtentTest test;
//	public static String reportPath;
	
//	public static ExtentReports getReportInstance() {
//		
//		if(extent==null) {
//			
//			String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
//			reportPath = "reports/ExtentReport_"+timestamp+".html";
//			reporter = new ExtentSparkReporter(reportPath);
//			
//			reporter.config().setDocumentTitle("Automation Test Report");
//			reporter.config().setReportName("Test Execution Report");
//			
//			extent = new ExtentReports();
//			extent.attachReporter(reporter);
//		}
//		
//		return extent;
//	}
//	
//	public static ExtentTest createTest(String testName) {
//		
//		test = getReportInstance().createTest(testName);
//		return test;
//	}
	
//	public static String captureScreenshot(WebDriver driver, String screenshotName) {
//		try {
//			
//			File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
//			String path= System.getProperty("user.dir")+ "/screenshots/"+screenshotName+".png";
//			System.out.println("Path for screenshot is : "+path);
//			FileUtils.copyFile(src, new File(path));
//			return path;
//			
//		}
//		catch (Exception e) {
//			e.printStackTrace();
//			return null;
//		}
//		
//	}

}









