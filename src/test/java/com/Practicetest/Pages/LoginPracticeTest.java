package com.Practicetest.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPracticeTest {

	WebDriver driver;

	// create Driver

	public LoginPracticeTest(WebDriver driver) {
		this.driver = driver;
	}

	@FindBy(id = "username")
	WebElement username;

	@FindBy(name = "password")
	WebElement password;

	@FindBy(xpath = "//*[@id=\"submit\"]")
	WebElement loginbtn;

	public void login_PracticeTest(String uname, String pass) {
		username.sendKeys(uname);
		password.sendKeys(pass);
		loginbtn.click();
	}
}
