package com.LearnFramework.Pages;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

import utility.BrowserFactory;
import utility.ConfigFileReader;
import utility.ExcelDataReader;
import utility.Helper;

public class BaseClass {

	public WebDriver driver;
	public ExcelDataReader excel;
	public ConfigFileReader config;

	@BeforeSuite
	public void setUp() {
		excel = new ExcelDataReader();
		config = new ConfigFileReader();
	}

	@BeforeClass
	public void BrowserTest() {
		driver = BrowserFactory.browserOptions(driver, config.getBrowser(), config.getAppURL());
	}

	@AfterClass
	public void teardown() {
		BrowserFactory.quitBrowser(driver);
	}

	@AfterMethod
	public void tearDownMethod(ITestResult result) {
		if (result.getStatus() == ITestResult.FAILURE) {
			Helper.capturedScreenshot(driver);
		}
	}

}
