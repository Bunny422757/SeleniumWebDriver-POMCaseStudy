package com.Practicetest.TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.Practicetest.Pages.LoginPracticeTest;

import helper.BrowserFactory;

public class ExecuteLoginPage {

	@Test
	public void CheckValidUser() {
		WebDriver driver = BrowserFactory.BrowserOptions("chrome","https://practicetestautomation.com/practice-test-login/");
		
		LoginPracticeTest loginPagePracticeTest = PageFactory.initElements(driver, LoginPracticeTest.class);
		loginPagePracticeTest.login_PracticeTest("student","Password123");
	}
}
