package api.utilities;
import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ReportUtils {
	
		
	    public static void clearReportsFolder(String folderPath) {
	        File folder = new File(folderPath);
	        if (folder.exists() && folder.isDirectory()) {
	            for (File file : folder.listFiles()) {
	                file.delete();  // delete each file
	            }
	        }
	    
	}
	    
	    public static String captureScreenshot(WebDriver driver, String screenshotName) {
			try {
				
				File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
				String path= System.getProperty("user.dir")+ "/screenshots/"+screenshotName+".png";
				System.out.println("Path for screenshot is : "+path);
				FileUtils.copyFile(src, new File(path));
				return path;
				
			}
			catch (Exception e) {
				e.printStackTrace();
				return null;
			}
			
		}
}



