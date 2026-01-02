package utility;
import java.io.File;
import java.sql.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
public class Helper {
	public static void capturedscreenshots(WebDriver driver) {
		
		 try {
			TakesScreenshot ts = (TakesScreenshot) driver;
			 File source = ts.getScreenshotAs(OutputType.FILE);
			 FileUtils.copyFile(source, new File("D:\\selenium Programmes\\HybridDrivenFrameworkUsingPageObjectModel\\Screenshot"  + getCurrentDateTime() + ".png"));
			 System.out.println("captured screenshot on failure");
		 }
		
		 catch (Exception e) {
			 System.out.println("Exception While Taking Screen Shot" + e.getMessage());
		 }
	}
	
	public static String getCurrentDateTime() {
		DateFormat customFormat = new SimpleDateFormat("MM_dd_yyyy_HH_mm_ss");
		Date currentdate=new Date(0);
		return customFormat.format(currentdate);
	}
}