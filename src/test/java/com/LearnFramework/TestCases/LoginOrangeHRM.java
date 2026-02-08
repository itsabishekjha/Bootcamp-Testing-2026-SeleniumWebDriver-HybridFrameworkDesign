package com.LearnFramework.TestCases;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.LearnFramework.Pages.BaseClass;
import com.LearnFramework.Pages.LoginPage;

import utility.ExcelDataReader;

public class LoginOrangeHRM extends BaseClass {
@Test

	public void loginApp() throws Exception {
		ExcelDataReader excel = new ExcelDataReader();
		excel.getStringData("LoginHRM", 0, 0);
		LoginPage loginHRM = PageFactory.initElements(driver, LoginPage.class);
		loginHRM.loginHRM(excel.getStringData("LoginHRM", 0, 0), excel.getStringData("LoginHRM", 0, 1));
		
	}
	
}

