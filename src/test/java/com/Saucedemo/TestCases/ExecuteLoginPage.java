package com.Saucedemo.TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.Saucedemo.Pages.LoginSauceDemo;

import helper.BrowserFactory;

public class ExecuteLoginPage {

	@Test
	public void CheckValidUser() {
		WebDriver driver = BrowserFactory.BrowserOptions("chrome","https://www.saucedemo.com/");
		
		LoginSauceDemo loginPageSauceDemo = PageFactory.initElements(driver, LoginSauceDemo.class);
		loginPageSauceDemo.login_SauceDemo("student","Password123");
	}
}
