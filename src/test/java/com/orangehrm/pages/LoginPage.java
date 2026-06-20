package com.orangehrm.pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {
	
	//calling addObject method in BasePage class in below constructor
	 public LoginPage() {
		 addObject("usernameTextbox", By.name("username"));
		 addObject("passwordTextbox", By.id("password"));
		 addObject("loginbutton", By.xpath("//input[@name='login']"));
		 addObject("forgotPassworklink",By.linkText("Forgot Password?"));
	 }
}
