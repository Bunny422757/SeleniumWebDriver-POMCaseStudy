package com.Signalhire.TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.Signalhire.Pages.LoginSignalHire;

import helper.BrowserFactory;

public class ExecuteLoginPage {

	@Test
	public void CheckValidUser() {
		WebDriver driver = BrowserFactory.BrowserOptions("chrome","https://www.signalhire.com/login");
		
		LoginSignalHire loginPageSignalHire = PageFactory.initElements(driver, LoginSignalHire.class);
		loginPageSignalHire.login_SignalHire("Pranav@gmail.com","Pranav12345");
	}
}
