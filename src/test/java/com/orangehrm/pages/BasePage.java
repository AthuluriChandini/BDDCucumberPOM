package com.orangehrm.pages;

import java.util.HashMap;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.orangehrm.base.BaseTest;

public class BasePage extends BaseTest {
	
	//will Create HashMap for storing Byclass Object and WebElement name storing
		 HashMap<String, By> objRepo = new HashMap<String, By>();
		 public void addObject(String logicalName,By by) {
			 objRepo.put(logicalName, by);
		 }
		 public void validateTitle(String expTitle) {
			 Assert.assertTrue(driver.getTitle().equals(expTitle));
		 }
		 //creating method to type text in textbox
		 public void type(String logicalName, String text)
		 {
			 getElement(logicalName).sendKeys(text);
		 }
		 public void click(String logicalName) {
			 getElement(logicalName).click();
		 }
		 private WebElement getElement(String logicalName) {
			 //if we provide the key here value of key will come(eg: usernameTextbox(Key):By.name("username")(Value)
			 By by = objRepo.get(logicalName); 
			 WebElement element = driver.findElement(by);
			return element;
			
			
		 }

}
