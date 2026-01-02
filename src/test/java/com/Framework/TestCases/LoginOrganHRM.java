package com.Framework.TestCases;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.Framework.pages.BaseClass;
import com.Framework.pages.LoginPage;

import utility.ExcelDataReader;

public class LoginOrganHRM extends BaseClass{
	@Test
	public void loginapp() throws Exception{
		ExcelDataReader excel=new ExcelDataReader();
		excel.getStringData(0, 0, 0);
		
		LoginPage loginhrm=PageFactory.initElements(driver, LoginPage.class);
		
		loginhrm.loginHRM(excel.getStringData(0, 0, 0),excel.getStringData(0, 0, 1));
		Thread.sleep(5000);
		
	}
}
