import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.annotations.BeforeSuite;

public class GoogleSearchTest {
	
	WebDriver driver; //Declare WebDriver at class level
	
	//@BeforeSuite: Runs before all tests in the entire suite
	@BeforeSuite
	public void setupSuite() {
		System.out.println("@BeforeSuite: setting up test suite environment (e.g. Report initialization) ---");
	}
	
	@AfterSuite
	public void tearDownSuite() {
		System.out.println("@AfterSuite: tearing down test suite environment (e.g. Final Report Generation) ---");
	}
	
	@BeforeTest
	public void setupTest() {
		System.out.println("@BeforeTest: preparing for sepecific test group (e.g. Test data Creation) ---");
	}
	
	@AfterTest
	public void tearDownTest() {
		System.out.println("@AfterTest: Cleaning up after specific test group (e.g. Test data Creation) ---");
	}
	
	@BeforeClass
	public void setupClass() {
		System.out.println("@BeforeClass: Initializing browser for GoogleSearchTest ---");
		//During Selenium 3 we used to have System.setProperty(); method here.
	}	
	
	@AfterClass
	public void tearDownClass() {
		System.out.println("@AfterClass: Cleaning up after GoogleSearchTest class ---");
	}
	
	@BeforeMethod //Runs before every @Test methods:
	public void setupMethod() {
		System.out.println("@BeforeMethod: Launching browser and navigating to Google Home Page ---");
		driver = new ChromeDriver(); //Launching Chrome
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.google.com/");
		System.out.println("Navigated to: " + driver.getCurrentUrl());
	}
	
	@AfterMethod //Close the browser:
	public void tearDownMethod() {
		System.out.println("@AfterMethod: Closing Browser ---");

		if(driver != null) {
			driver.quit();
		}
	}
	
	//This will tell you whether the test passed or failed
	@Test (priority = 1)
	public void titleTest() {
		String expectedTitle = "Google";
		System.out.println("Expected title: " + expectedTitle);
		String actualTitle = driver.getTitle();
		System.out.println("Actual title: " + actualTitle);
		Assert.assertEquals(actualTitle, expectedTitle);
	}
	
	@Test (priority = 2)
	public void googleSearchTestWithValidKeyword() throws InterruptedException {
		System.out.println("Search test with valid keyword");
		WebElement searchBox = driver.findElement(By.name("q"));
		searchBox.sendKeys("Selenium WebDriver");
		searchBox.submit(); //similar to keys.enter
		String expectedTitle = "Selenium WebDriver - Google Search";
		String actualTitle = driver.getTitle();
		System.out.println("Actual title: " + actualTitle);
		Assert.assertEquals(actualTitle, expectedTitle);
		Thread.sleep(1000);
	}
}
