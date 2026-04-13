package api.payload;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import api.test.IncidentTests;
import api.utilities.EncodeBase64;
import api.utilities.ExtentReportManager;

public class Change {
	    

	    String tableName;
	    String short_description;
	    String description;
	    String type;
	    public String getTableName() {
			return tableName;
		}
		public void setTableName(String tableName) {
			this.tableName = tableName;
		}
		public String getShort_description() {
			return short_description;
		}
		public void setShort_description(String short_description) {
			this.short_description = short_description;
		}
		public String getDescription() {
			return description;
		}
		public void setDescription(String description) {
			this.description = description;
		}
		public String getType() {
			return type;
		}
		public void setType(String type) {
			this.type = type;
		}
		
	    
	    
	    }


