package tests;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class BasicTest {
	WebDriver driver;
	Properties prop;
	
	@BeforeClass
	public void setUp() throws IOException {
		//Load the properties class:
		prop = new Properties(); //Creating an object here
		FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
		prop.load(fis);
		
		//Launch the browser:
		String browser = prop.getProperty("browser");
		//Get the URL:
		String url = prop.getProperty("baseUrl");
		
		//By using equalsIgnoreCase: 
		//As long as the spelling is correct, it wont create any problems with upper/ lower case
		//of what is being passed "Chrome".
		if(browser.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
		} else if(browser.equalsIgnoreCase("Firefox")) {
			driver = new FirefoxDriver();
		} else {
			System.out.println("This browser is not supported.");
		}
		
		driver.get(url);
	}
	
	@Test
	public void verifyAppLaunch() { //Method name should reflect what you're doing
		//Assertion to confirm that correct page is opened:
		String expectedTitle = "Target : Expect More. Pay Less.";
		String actualTitle = driver.getTitle();
		Assert.assertEquals(expectedTitle, actualTitle);
	}
	@AfterClass
	public void tearDown() {
		if(driver!=null) {
			driver.quit();
		}
	}

}
