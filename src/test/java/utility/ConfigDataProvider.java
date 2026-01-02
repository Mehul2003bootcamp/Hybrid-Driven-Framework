package utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigDataProvider {
Properties pro;
	
	public ConfigDataProvider() {
		
		try {
			File src =new File("D:\\selenium Programmes\\HybridDrivenFrameworkUsingPageObjectModel\\Configuration\\config.properties");
			FileInputStream fis=new FileInputStream(src);
			pro=new Properties();
			pro.load(fis);
		} catch (IOException e) {
//			e.printStackTrace();
			System.out.println(e.getMessage());
		}
	}
	
	public String getBrowser() {
		String path=pro.getProperty("Browser");
		return path;
	}
	
	
	
	public String geturl() {
		String path=pro.getProperty("baseurl");
		return path;
	}
	
	
}
