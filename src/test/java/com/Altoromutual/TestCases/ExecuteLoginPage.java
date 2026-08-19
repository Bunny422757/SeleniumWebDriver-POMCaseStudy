package com.Altoromutual.TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.Altoromutual.Pages.LoginAltoroMutual;

import helper.BrowserFactory;

public class ExecuteLoginPage {

	@Test
	public void CheckValidUser() {
		WebDriver driver = BrowserFactory.BrowserOptions("chrome","https://altoro.testfire.net/login.jsp");
		
		LoginAltoroMutual loginPageAltoroMutual = PageFactory.initElements(driver, LoginAltoroMutual.class);
		loginPageAltoroMutual.login_AltoroMutual("student","Password123");
	}
}
