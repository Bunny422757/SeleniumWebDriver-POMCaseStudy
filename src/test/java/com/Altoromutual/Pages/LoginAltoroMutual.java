package com.Altoromutual.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginAltoroMutual {

	WebDriver driver;

	// create Driver

	public LoginAltoroMutual(WebDriver driver) {
		this.driver = driver;
	}

	@FindBy(id = "uid")
	WebElement username;

	@FindBy(name = "passw")
	WebElement password;

	@FindBy(xpath = "//input[@name='btnSubmit']")
	WebElement loginbtn;

	public void login_AltoroMutual(String uname, String pass) {
		username.sendKeys(uname);
		password.sendKeys(pass);
		loginbtn.click();
	}
}
