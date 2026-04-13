package api.test;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.Assert;
import org.testng.annotations.Test;
import api.endpoints.ChangeEndPoints;
import api.endpoints.Routes;
import api.payload.Change;
import api.utilities.EncodeBase64;
import api.utilities.ExtentReportManager;
import io.restassured.response.Response;
import java.time.Duration;

public class ChangeTests extends EncodeBase64 {



Change changePayload;
String recordURL;
private String sys_id;
public static String changeNumber;
public static String apiDesc, apiShortDesc, uiChangeNumber, apiType;


@BeforeClass
public void setUpData() {
changePayload = new Change();
changePayload.setTableName("change_request");
changePayload.setShort_description("Test Hemlata");
changePayload.setDescription("Create Normal Change Request");
changePayload.setType("Normal");
}

@Test(priority = 1)
public void testPostChange() throws InterruptedException {

Response response = ChangeEndPoints.postChange(changePayload);

System.out.println("Response is : " +response.asPrettyString());

changeNumber = response.jsonPath().getString("result.number");
System.out.println("Created Change Number is : " +changeNumber);

apiDesc = response.jsonPath().getString("result.description");
apiShortDesc = response.jsonPath().getString("result.short_description");
apiType = response.jsonPath().getString("result.type");
sys_id = response.jsonPath().getString("result.sys_id");

Assert.assertEquals(response.statusCode(), 201);
ExtentReportManager.logStep("Normal Change created successfully " + changeNumber);

Assert.assertEquals(apiShortDesc, changePayload.getShort_description());
Assert.assertEquals(apiDesc, changePayload.getDescription());
Assert.assertEquals(
	    response.jsonPath().getString("result.type").toLowerCase(),
	    "normal"
	);


System.out.println("Short Desc is : " +changePayload.getShort_description());
System.out.println("Desc is : " +changePayload.getDescription());

System.out.println("Change Type is : " +changePayload.getType());

//EncodeBase64.launchBrowser();
}

@Test(priority = 2)
public void openChange() throws InterruptedException {

driver.get("https://dev350073.service-now.com/change_request.do?sys_id=" + sys_id);
ExtentReportManager.logStep("Opening Change");

// Step 2 - Wait for Changes number field
Thread.sleep(3000);
String uiChangeNumber = driver.findElement(By.xpath("//*[@id=\"change_request.number\"]")).getAttribute("value");

System.out.println("Change Number :" +uiChangeNumber);
String uiShortDesc = driver.findElement(By.xpath("//*[@id=\"change_request.short_description\"]")).getAttribute("value");

System.out.println("UI SD Is :" +uiShortDesc);
String uiDesc = driver.findElement(By.xpath("//*[@id=\"change_request.description\"]")).getAttribute("value");

System.out.println("UI D Is :" +uiDesc);

String uiType = driver.findElement(By.xpath("//*[@id=\"change_request.type\"]")).getAttribute("value");

System.out.println("UI Type Is :" +uiType);

// Step 4 - Validate

Assert.assertEquals(uiChangeNumber, changeNumber);
ExtentReportManager.logStep("Normal Change matched: API='" + changeNumber + "', UI='" + uiChangeNumber + "'");

Assert.assertEquals(uiType, apiType);
ExtentReportManager.logStep("Change Type matched: API='" + apiType + "', UI='" + uiType + "'");

Assert.assertEquals(uiShortDesc, apiShortDesc);
ExtentReportManager.logStep("Short Description matched: API='" + apiShortDesc + "', UI='" + uiShortDesc + "'");

Assert.assertEquals(uiDesc, apiDesc);
ExtentReportManager.logStep("Description matched: API='" + apiDesc + "', UI='" + uiDesc + "'");

}

@Test(priority = 3)

public void testGetChangeByTableName() {         
    
    Response response = ChangeEndPoints.getChange(this.changePayload.getTableName(), sys_id);
    System.out.println(response.asPrettyString());
    String sys_id = response.jsonPath().getString("result.sys_id");
    String recordUrl = Routes.base_url + "/nav_to.do?uri=change_request.do?sys_id=" + sys_id;
    this.recordURL = recordUrl;        
   System.out.println(recordURL);
    System.out.println("Validating Status code");
    
    Assert.assertEquals(response.statusCode(), 200);
    ExtentReportManager.logStep("GET Change successfully " + changeNumber);    
    ExtentReportManager.logStep("Status code matched: Actual ='" + response.statusCode() + "', Expected ='" + 200 + "'");

    driver.get(recordURL);
} 

@Test(priority = 4)
public void testPutChange() throws InterruptedException {
    
    
    changePayload.setDescription("Test 123");
    changePayload.setShort_description("Change SD changed");
    
    Response response = ChangeEndPoints.putChange(sys_id,changePayload);        
    
    ExtentReportManager.logStep("Updated Change successfully " + changeNumber);
    
    apiDesc = response.jsonPath().getString("result.description");
    apiShortDesc = response.jsonPath().getString("result.short_description");        
 //   apiType = response.jsonPath().getString("result.Type");
    
    System.out.println(response.asPrettyString());
    Assert.assertEquals(response.statusCode(), 200);
    
    Assert.assertEquals(apiShortDesc, changePayload.getShort_description(), "short_description mismatch!");
    Assert.assertEquals(apiDesc, changePayload.getDescription(), "description mismatch!");
    //Assert.assertEquals(apiDesc, changePayload.getDescription(), "Type mismatch!");
    
    //Open Change and verify updated data
    openChange();        
    
    }
    
@Test(priority = 5)
public void testDeleteChangebySysId() {
     
    Response response = ChangeEndPoints.deleteChange(this.changePayload.getTableName(), sys_id);
    System.out.println(response.asPrettyString());
    //String sys_id = response.jsonPath().getString("result.sys_id");
    //String recordUrl = Routes.base_url + "/now/nav/ui/classic/params/target/incident.do?sys_id=" + sys_id;
    //this.recordURL = recordUrl;        

    System.out.println("Validating Status code");
    
    Assert.assertEquals(response.statusCode(), 204);
    ExtentReportManager.logStep("Deleted Change successfully " + changeNumber);    
    ExtentReportManager.logStep("Status code matched: Actual ='" + response.statusCode() + "', Expected ='" + 204 + "'");

    
        // Step 2: Validate on UI
        ExtentReportManager.logStep("Search for Deleted Change");
        driver.get("https://dev350073.service-now.com/change_request_list");
      //  driver.switchTo().frame("gsft_main");
        WebElement searchBox = driver.findElement(By.xpath("//input[@placeholder='Search']"));
        
        searchBox.sendKeys(changeNumber + Keys.ENTER);            
        
        try {
            WebElement noRecords = driver.findElement(By.xpath("//*[contains(text(),'No records to display')]"));
            Assert.assertTrue(noRecords.isDisplayed(), "Change still exists in UI!");
            ExtentReportManager.logStep("Change " + changeNumber + " is not visible in UI after deletion.");
        } catch (NoSuchElementException e) {                
            ExtentReportManager.logStep("Change " + changeNumber + " still appears in UI.");
            Assert.fail();
        }
}
}
