package api.test;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;

import api.endpoints.IncidentEndPoints;
import api.endpoints.Routes;
import api.payload.Incident;
import api.utilities.EncodeBase64;
import api.utilities.ExtentReportManager;
import api.utilities.ReportUtils;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.response.Response;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class IncidentTests extends EncodeBase64 {
	
	
	Incident incidentPayload;
	String recordURL;
	private String sys_id;
	public static String incidentNumber;
	public static String apiDesc, apiShortDesc, uiIncidentNumber;
	
	
	private ExtentTest test;
	//private ExtentReportManager test;

	@BeforeClass
	public void setUpData() {
		incidentPayload = new Incident();
		incidentPayload.setTableName("incident");
		incidentPayload.setShort_description("Unable to login");
		incidentPayload.setDescription("Server Issue");

	}
	   

	@Test(priority = 1)
	public void testPostIncident() throws InterruptedException {

		//ReportUtils.clearReportsFolder("C:\\Users\\Hemlata Bhujbal\\git\\APIRepository\\APIAutomationTest\\reports");
		
		
		Response response = IncidentEndPoints.postIncident(incidentPayload);

		System.out.println(response.asPrettyString());
		System.out.println("Status Code: " + response.getStatusCode());

		System.out.println("Incident Number: " + response.jsonPath().getString("result.number"));

		incidentNumber = response.jsonPath().getString("result.number");

		apiDesc = response.jsonPath().getString("result.description");
		apiShortDesc = response.jsonPath().getString("result.short_description");
		sys_id = response.jsonPath().getString("result.sys_id");

		
		Assert.assertEquals(response.statusCode(), 201);
		ExtentReportManager.logStep("Incident created successfully " + incidentNumber);
		ExtentReportManager.logStep("Status code matched: Actual ='" + response.statusCode() + "', Expected ='" + 201 + "'");
		
		System.out.println("Validating short_description field");
		Assert.assertEquals(apiShortDesc, incidentPayload.getShort_description(), "short_description mismatch!");

		System.out.println("Validating description field");
		Assert.assertEquals(apiDesc, incidentPayload.getDescription(), "description mismatch!");		
		
		//EncodeBase64.launchBrowser();

		}

	@Test(priority = 2)
	public void openIncident() throws InterruptedException {		

		Thread.sleep(2000);

		driver.get("https://dev350073.service-now.com/incident_list");

		ExtentReportManager.logStep("Opening incident");
		
		Thread.sleep(2000);

		// Search Incident record on table

		System.out.println(incidentNumber);
		WebElement globalSearchBox = driver.findElement(By.xpath("//input[@class='form-control' and @type='search']"));
		globalSearchBox.sendKeys(incidentNumber);
		Thread.sleep(1000);
		globalSearchBox.sendKeys(Keys.ENTER);

		Thread.sleep(2000);

		// Open incident
		List<WebElement> openINC = driver.findElements(By.xpath("//table[@id='incident_table']/tbody/tr/td[3]"));
		for (WebElement ele2 : openINC) {
			String currentINC = ele2.getText();
			if (currentINC.contains(incidentNumber)) {
				ele2.click();
				break;
			}
		}

		// Step 2 - Wait for Incident number field
		Thread.sleep(3000);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		WebElement numberField = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='incident.number']")));

		String uiShortDesc = driver.findElement(By.id("incident.short_description")).getAttribute("value");
		String uiDesc = driver.findElement(By.id("sys_original.incident.description")).getAttribute("value");

		// Step 3 - Read Incident number from UI

		String uiIncidentNumber = numberField.getAttribute("value");

		// Step 4 - Validate
		
		Assert.assertEquals(uiIncidentNumber, incidentNumber);
		ExtentReportManager.logStep("Incident matched: API='" + incidentNumber + "', UI='" + uiIncidentNumber + "'");
		
		Assert.assertEquals(uiShortDesc, apiShortDesc);
		ExtentReportManager.logStep("Short Description matched: API='" + apiShortDesc + "', UI='" + uiShortDesc + "'");
		
		Assert.assertEquals(uiDesc, apiDesc);
		ExtentReportManager.logStep("Description matched: API='" + apiDesc + "', UI='" + uiDesc + "'");	

	}

	@Test(priority = 3)
	public void testGetIncidentByTableName() {
		
		Response response = IncidentEndPoints.getIncident(this.incidentPayload.getTableName(), sys_id);
		System.out.println(response.asPrettyString());
		String sys_id = response.jsonPath().getString("result.sys_id");
		String recordUrl = Routes.base_url + "/now/nav/ui/classic/params/target/incident.do?sys_id=" + sys_id;
		this.recordURL = recordUrl;		

		System.out.println("Validating Status code");
		
		Assert.assertEquals(response.statusCode(), 200);
		ExtentReportManager.logStep("GET Incident successfully " + incidentNumber);	
		ExtentReportManager.logStep("Status code matched: Actual ='" + response.statusCode() + "', Expected ='" + 200 + "'");

		driver.get(recordURL);
		
	}
	
	@Test(priority = 4)
	public void testPutIncident() throws InterruptedException {
		
		
		incidentPayload.setDescription("Mobile App Issue");
		incidentPayload.setShort_description("Unable to take screenshots");
		
		Response response = IncidentEndPoints.putIncident(sys_id,incidentPayload);		
		
		ExtentReportManager.logStep("Updated Incident successfully " + incidentNumber);
		
		apiDesc = response.jsonPath().getString("result.description");
		apiShortDesc = response.jsonPath().getString("result.short_description");		

		System.out.println(response.asPrettyString());
		Assert.assertEquals(response.statusCode(), 200);
		
		Assert.assertEquals(apiShortDesc, incidentPayload.getShort_description(), "short_description mismatch!");
		Assert.assertEquals(apiDesc, incidentPayload.getDescription(), "description mismatch!");
		
		//Open Incident and verify updated data
		openIncident();		
		
		}
	
	@Test(priority = 5)
	public void testDeleteIncidentbySysId() {
		
		Response response = IncidentEndPoints.deleteIncident(this.incidentPayload.getTableName(), sys_id);
		System.out.println(response.asPrettyString());
		//String sys_id = response.jsonPath().getString("result.sys_id");
		//String recordUrl = Routes.base_url + "/now/nav/ui/classic/params/target/incident.do?sys_id=" + sys_id;
		//this.recordURL = recordUrl;		

		System.out.println("Validating Status code");
		
		Assert.assertEquals(response.statusCode(), 204);
		ExtentReportManager.logStep("Deleted Incident successfully " + incidentNumber);	
		ExtentReportManager.logStep("Status code matched: Actual ='" + response.statusCode() + "', Expected ='" + 204 + "'");

		
		    // Step 2: Validate on UI
		    ExtentReportManager.logStep("Search for Deleted incident");
		    driver.get("https://dev350073.service-now.com/incident_list");		    

		    WebElement searchBox = driver.findElement(By.xpath("//input[@placeholder='Search']"));		    
		  
		    searchBox.sendKeys(incidentNumber + Keys.ENTER);		    
		    
		    try {
		        WebElement noRecords = driver.findElement(By.xpath("//*[contains(text(),'No records to display')]"));
		        Assert.assertTrue(noRecords.isDisplayed(), "Incident still exists in UI!");
		        ExtentReportManager.logStep("Incident " + incidentNumber + " is not visible in UI after deletion.");
		    } catch (NoSuchElementException e) {		    	
		    	ExtentReportManager.logStep("Incident " + incidentNumber + " still appears in UI.");
		    	Assert.fail();
		    }

		    
		   
		
	}
      
}
