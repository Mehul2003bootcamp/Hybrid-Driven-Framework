package com.Framework.pages;

import javax.naming.spi.DirStateFactory.Result;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import utility.BrowserFactory;
import utility.ConfigDataProvider;
import utility.ExcelDataReader;
import utility.Helper;

public class BaseClass {
	public WebDriver driver;
	public ExcelDataReader excel;
	public ConfigDataProvider config;
	
	@BeforeSuite
	public void setup() {
		excel=new ExcelDataReader();
		config=new ConfigDataProvider();
		driver=BrowserFactory.BrowserOptions(driver, config.getBrowser(), config.geturl());
	}
	
	@BeforeClass
	public void BrowserTest() {
		
	}
	
	@AfterClass
	public void tearDown() {
		BrowserFactory.closeBrowser(driver);
	}
	
	@AfterMethod
	public void teardownmethod(ITestResult test) {
		if(test.getStatus()==ITestResult.FAILURE) {
			Helper.capturedscreenshots(driver);
		}
	}
	
}
