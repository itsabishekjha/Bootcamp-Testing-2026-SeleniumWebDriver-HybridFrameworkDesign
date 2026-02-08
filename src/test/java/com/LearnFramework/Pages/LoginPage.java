package com.LearnFramework.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage {

	WebDriver driver;

	//create constructor
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	@FindBy(id= "log_email")
	WebElement email;
	
	@FindBy(id = "log_password")
	WebElement password;
	
	@FindBy(xpath = "//input[@name='log_submit']")
	WebElement loginbtn;
	
	//create method
	public void loginHRM(String Uname, String Pass) {
		email.sendKeys(Uname);
		password.sendKeys(Pass);
		loginbtn.click();
	}
	
}
