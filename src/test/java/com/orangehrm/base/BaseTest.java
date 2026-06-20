package com.orangehrm.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.orangehrm.exceptions.FrameworkException;
import com.orangehrm.utils.CommonUtilities;

public class BaseTest {
	
	public static WebDriver driver;
	// creating object for CommonUtilities class to use methods in it
	public static CommonUtilities common = new CommonUtilities();
	//method is calling multiple times
	public static void launchApplication(){
		driver=BaseTest.getDriver();
		driver.get(common.getProperty("url"));
		driver.manage().window().maximize();
		//To delete cookies
		driver.manage().deleteAllCookies();
	}
	public static WebDriver getDriver() {
		
		if(driver==null) {
			String browserName = common.getProperty("browser");
			switch (browserName.toLowerCase()) {
			case "chrome" :
				driver=new ChromeDriver();
				//ChainTestListener.log("Chrome borwser has been started");
				break;

			case "firefox" :
				driver=new FirefoxDriver();
				
				break;
				
			case "edge" :
				driver=new EdgeDriver();
				
				break;
				
			default:
				
				FrameworkException fe=new FrameworkException("please pass the right browser ..choose chrome/firefox/edge");
				throw new FrameworkException("Invalid Browser Exception");
			}
			
		}
		return driver;
		
	}
}
