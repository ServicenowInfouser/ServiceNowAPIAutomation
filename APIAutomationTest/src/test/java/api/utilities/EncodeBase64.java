package api.utilities;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;

import api.endpoints.Routes;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import java.lang.reflect.Method;
import io.restassured.specification.RequestSpecification;


public class EncodeBase64 {
	
	protected static WebDriver driver;
    protected static ExtentReports extent;
    protected ExtentTest test;
    
    protected static String baseUrl = Routes.base_url;
    protected static String username = "admin";
    protected static String password = "Iy1dT%lEiG+1";

    protected static RequestSpecification requestSpec;
    
    //Code to get baseDriver details
    //protected WebDriver driver = new ChromeDriver();

    @BeforeSuite
    public static void setup() {
        requestSpec = new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .setAuth(RestAssured.basic(username, password))
                .build();  
        
        launchBrowser();
        
        
            } 
       public static void launchBrowser() {
    	
    	String browser = System.getProperty("browser", "chrome");

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        }
        
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(Routes.base_url);
        driver.findElement(By.id("user_name")).sendKeys("admin");
        driver.findElement(By.id("user_password")).sendKeys("Iy1dT%lEiG+1");
        driver.findElement(By.id("sysverb_login")).click();
    }
    
    
    
    @AfterSuite
    public static void closeBrowser() {
    	if (driver != null) 
    	{ 
    		driver.quit();
    	}
    }
    
    public WebDriver getDriver() 
    { return driver; 
    }
    
    
//    @AfterClass
//    public void afterClass() {
//        ExtentTest endMarker = ExtentReportManager.getExtent().createTest(
//            "----End of all Incident tests----"
//        );
//        endMarker.pass("IncidentTests execution completed.");
//    }




    
//    @AfterSuite
//    public void teardown() {  
//         
//        extent.flush();        
//        
//    }
    
//    @AfterMethod(alwaysRun=true)
//    public void tearDown(ITestResult result) {
//        
//        if(result.getStatus() == ITestResult.FAILURE && driver != null ) {
//            
//            String screenshotPath = ExtentReportManager.captureScreenshot(driver, "fail");
//            test.fail("Test Failed.. Check Screenshot", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
//        }        
//        
//    }


}