package utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserFactory {
	public static WebDriver BrowserOptions(WebDriver driver1, String browser,String url) {

		if (browser.equalsIgnoreCase("Chrome") || browser.equalsIgnoreCase("GC")
				|| browser.equalsIgnoreCase("Google Chrome")) {
			System.setProperty("webdriver.chrome.driver", "D:\\selenium Programmes\\HybridDrivenFrameworkUsingPageObjectModel\\Chrome Browser driver\\chromedriver.exe");
			driver1 = new ChromeDriver();
			driver1.manage().window().maximize();
		} else if (browser.equalsIgnoreCase("FF") || browser.equalsIgnoreCase("Firefox")
				|| browser.equalsIgnoreCase("Mozila")) {
		//	System.setProperty("webdriver.gecko.driver", "C:\\SeleniumJars\\DropDownListBox\\FirefoxBrowserJars\\geckodriver.exe");
			driver1 = new FirefoxDriver();
			driver1.manage().window().maximize();
		} else if (browser.equalsIgnoreCase("Edge") || browser.equalsIgnoreCase("EG")
				|| browser.equalsIgnoreCase("Microsoft Edge")) {
			System.setProperty("webdriver.edge.driver", "D:\\selenium Programmes\\HybridDrivenFrameworkUsingPageObjectModel\\Edge Browser driver\\msedgedriver.exe");
			driver1 = new EdgeDriver();
			driver1.manage().window().maximize();
		} else {
			System.out.println("Sorry we do not support this browser");
		}
		
		driver1.manage().window().maximize();
		driver1.get(url);
		return driver1;
	}
	public static void closeBrowser(WebDriver driver) {
		driver.quit();
	}
}
