package api.test;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;

import api.endpoints.IncidentEndPoints;
import api.endpoints.ProblemEndPoints;
import api.endpoints.Routes;
import api.payload.Incident;
import api.payload.Problem;
import api.utilities.EncodeBase64;
import api.utilities.ExtentReportManager;
import api.utilities.ReportUtils;
import io.restassured.response.Response;

public class ProblemTests extends EncodeBase64 {
	
	Problem problemPayload;
	String recordURL;
	private String sys_id;
	public static String problemNumber;
	public static String apiDesc, apiShortDesc, apiCategory, apiAssignedTo,uiProblemNumber;
	
	
	private ExtentTest test;
	//private ExtentReportManager test;

	@BeforeClass
	public void setUpData() {
		problemPayload = new Problem();
		problemPayload.setTableName("problem");
		problemPayload.setShort_description("Laptop is very slow");
		problemPayload.setDescription("It is stopped responding");
		problemPayload.setCategory("network");
		problemPayload.setAssigned_to("26fbff173b331300ad3cc9bb34efc4bd");

	}
	   

	@Test(priority = 1)
	public void testPostProblem() throws InterruptedException {

		//ReportUtils.clearReportsFolder("C:\\Users\\Hemlata Bhujbal\\git\\APIRepository\\APIAutomationTest\\reports");
		
		
		Response response = ProblemEndPoints.postProblem(problemPayload);

		System.out.println(response.asPrettyString());
		System.out.println("Status Code: " + response.getStatusCode());

		System.out.println("Problem Number: " + response.jsonPath().getString("result.number"));

		problemNumber = response.jsonPath().getString("result.number");

		apiDesc = response.jsonPath().getString("result.description");
		apiShortDesc = response.jsonPath().getString("result.short_description");
		sys_id = response.jsonPath().getString("result.sys_id");
		apiCategory = response.jsonPath().getString("result.category");
		apiAssignedTo= response.jsonPath().getString("result.assigned_to.value");

		
		Assert.assertEquals(response.statusCode(), 201);
		ExtentReportManager.logStep("Problem created successfully " + problemNumber);
		ExtentReportManager.logStep("Status code matched: Actual ='" + response.statusCode() + "', Expected ='" + 201 + "'");
		
		System.out.println("Validating short_description field");
		Assert.assertEquals(apiShortDesc, problemPayload.getShort_description(), "short_description mismatch!");

		System.out.println("Validating description field");
		Assert.assertEquals(apiDesc, problemPayload.getDescription(), "description mismatch!");
		Assert.assertEquals(apiCategory, problemPayload.getCategory(), "category mismatch!");
		Assert.assertEquals(apiAssignedTo, problemPayload.getAssigned_to(), "Assigned to mismatch!");
		
		//EncodeBase64.launchBrowser();

		}
	
	@Test(priority = 2)
	public void openProblem() throws InterruptedException {		

		Thread.sleep(2000);

		driver.get("https://dev350073.service-now.com/problem_list");

		ExtentReportManager.logStep("Opening problem");
		
		Thread.sleep(2000);

		// Search Incident record on table

		System.out.println(problemNumber);
		WebElement globalSearchBox = driver.findElement(By.xpath("//input[@class='form-control' and @type='search']"));
		globalSearchBox.sendKeys(problemNumber);
		Thread.sleep(1000);
		globalSearchBox.sendKeys(Keys.ENTER);

		Thread.sleep(2000);

		// Open incident
		List<WebElement> openINC = driver.findElements(By.xpath("//table[@id='problem_table']/tbody/tr/td[3]"));
		for (WebElement ele2 : openINC) {
			String currentProblem = ele2.getText();
			if (currentProblem.contains(problemNumber)) {
				ele2.click();
				break;
			}
		}

		// Step 2 - Wait for Incident number field
		Thread.sleep(3000);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		WebElement numberField = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='sys_readonly.problem.number']")));

		String uiShortDesc = driver.findElement(By.id("problem.short_description")).getAttribute("value");
		String uiDesc = driver.findElement(By.id("sys_original.problem.description")).getAttribute("value");
		String uiCategory = driver.findElement(By.id("problem.category")).getAttribute("value");
		System.out.println(uiCategory);
        String uiAssignedTo=driver.findElement(By.id("sys_display.problem.assigned_to")).getAttribute("value");
        System.out.println(uiAssignedTo);

		// Step 3 - Read Incident number from UI

		String uiProblemNumber = numberField.getAttribute("value");
		
		String AssignedToName = ProblemEndPoints.resolveSysIdToName(apiAssignedTo);
		System.out.println(AssignedToName);

		// Step 4 - Validate
		
		Assert.assertEquals(uiProblemNumber, problemNumber);
		ExtentReportManager.logStep("Problem matched: API='" + problemNumber + "', UI='" + uiProblemNumber + "'");
		
		Assert.assertEquals(uiShortDesc, apiShortDesc);
		ExtentReportManager.logStep("Short Description matched: API='" + apiShortDesc + "', UI='" + uiShortDesc + "'");
		
		Assert.assertEquals(uiCategory, apiCategory);
		ExtentReportManager.logStep("Category matched: API='" + apiCategory + "', UI='" + uiCategory + "'");	
		Assert.assertEquals(uiAssignedTo, AssignedToName);
		ExtentReportManager.logStep("AssignedTo matched: API='" + AssignedToName + "', UI='" + uiAssignedTo + "'");
		Assert.assertEquals(uiDesc, apiDesc);
		ExtentReportManager.logStep("Description matched: API='" + apiDesc + "', UI='" + uiDesc + "'");

	}
	
	@Test(priority = 3)
	public void testGetProblemByTableName() {
		
		Response response = ProblemEndPoints.getProblem(this.problemPayload.getTableName(), sys_id);
		System.out.println(response.asPrettyString());
		String sys_id = response.jsonPath().getString("result.sys_id");
		String recordUrl = Routes.base_url + "/now/nav/ui/classic/params/target/problem.do?sys_id=" + sys_id;
		this.recordURL = recordUrl;		

		System.out.println("Validating Status code");
		
		Assert.assertEquals(response.statusCode(), 200);
		ExtentReportManager.logStep("GET Problem successfully " + problemNumber);	
		ExtentReportManager.logStep("Status code matched: Actual ='" + response.statusCode() + "', Expected ='" + 200 + "'");

		driver.get(recordURL);
		
	}
	
	@Test(priority = 4)
	public void testPutProblem() throws InterruptedException {
		
		
		problemPayload.setDescription("Issue with Wi-fi connection");
		problemPayload.setShort_description("Wi-Fi Router");
		problemPayload.setCategory("database");
		problemPayload.setAssigned_to("38cb3f173b331300ad3cc9bb34efc4d6");
		
		Response response = ProblemEndPoints.putProblem(sys_id,problemPayload);		
		
		ExtentReportManager.logStep("Updated Problem successfully " + problemNumber);
		
		apiDesc = response.jsonPath().getString("result.description");
		apiShortDesc = response.jsonPath().getString("result.short_description");
		apiCategory=response.jsonPath().getString("result.category");
		apiAssignedTo=response.jsonPath().getString("result.assigned_to.value");

		System.out.println(response.asPrettyString());
		Assert.assertEquals(response.statusCode(), 200);
		
		Assert.assertEquals(apiShortDesc, problemPayload.getShort_description(), "short_description mismatch!");
		Assert.assertEquals(apiDesc, problemPayload.getDescription(), "description mismatch!");
		Assert.assertEquals(apiCategory, problemPayload.getCategory(), "Category mismatch!");
		Assert.assertEquals(apiAssignedTo, problemPayload.getAssigned_to(), "Assigned_To mismatch!");
		
		//Open Problem and verify updated data
		openProblem();		
		
		}
	
	@Test(priority = 5)
	public void testDeleteProblembySysId() {
		
		Response response = ProblemEndPoints.deleteProblem(this.problemPayload.getTableName(), sys_id);
		System.out.println(response.asPrettyString());
		//String sys_id = response.jsonPath().getString("result.sys_id");
		//String recordUrl = Routes.base_url + "/now/nav/ui/classic/params/target/incident.do?sys_id=" + sys_id;
		//this.recordURL = recordUrl;		

		System.out.println("Validating Status code");
		
		Assert.assertEquals(response.statusCode(), 204);
		ExtentReportManager.logStep("Deleted Problem successfully " + problemNumber);	
		ExtentReportManager.logStep("Status code matched: Actual ='" + response.statusCode() + "', Expected ='" + 204 + "'");

		
		    // Step 2: Validate on UI
		    ExtentReportManager.logStep("Search for Deleted incident");
		    driver.get("https://dev350073.service-now.com/problem_list");		    

		    WebElement searchBox = driver.findElement(By.xpath("//input[@placeholder='Search']"));		    
		  
		    searchBox.sendKeys(problemNumber + Keys.ENTER);		    
		    
		    try {
		        WebElement noRecords = driver.findElement(By.xpath("//*[contains(text(),'No records to display')]"));
		        Assert.assertTrue(noRecords.isDisplayed(), "Problem still exists in UI!");
		        ExtentReportManager.logStep("Problem " + problemNumber + " is not visible in UI after deletion.");
		    } catch (NoSuchElementException e) {		    	
		    	ExtentReportManager.logStep("Problem " + problemNumber + " still appears in UI.");
		    	Assert.fail();
		    }

		    
		   
		
	}

}
