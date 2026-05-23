package com.store.pages;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

import com.store.utilities.BrowserFactory;
import com.store.utilities.ConfigDataProvider;
import com.store.utilities.ExcelDataProvider;
import com.store.utilities.Helper;

public class BaseClass {
	public WebDriver driver; //make this public, LoginTest class initElements 'driver' wont throw an error
	public ExcelDataProvider excel; //global variable under class
	public ConfigDataProvider config; //global
	
	@BeforeSuite
	public void setupSuite() {
		excel = new ExcelDataProvider();
		config = new ConfigDataProvider();
	}
	
	@BeforeClass
	public void setUp() {
		//import your browser factory class, then open(dot) driver, browser, application
		driver = BrowserFactory.openApplication(driver, config.getBrowser(), config.getUrl());
	}
	
	@AfterClass
	public void tearDown() {
		driver.close();

	}
	
	@AfterMethod
	public void tearDownMethod(ITestResult result) { //ITestResult interface
		if(result.getStatus()==ITestResult.FAILURE) {
			Helper.captureScreenshot(driver);
		} else if (result.getStatus()==ITestResult.SUCCESS) {
			Helper.captureScreenshot(driver);
		}
	}
}
