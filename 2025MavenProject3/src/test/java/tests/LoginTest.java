package tests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.SwagLabsPage;

public class LoginTest {
WebDriver driver;

	@Test
	public void testValidLogin() {
		HomePage homePage = new HomePage(driver); //make an object out of homepage class
		homePage.login("standard_user", "secret_sauce");
		SwagLabsPage swagLabPage = new SwagLabsPage(driver);
		boolean status = swagLabPage.pageTitleIsDisplayed();
		Assert.assertTrue(status); //without assertion there is no validation
		System.out.println("Login test passed.");
	}
	
	@BeforeClass
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.saucedemo.com/");
	}
	
	@AfterTest
	public void tearDown() {
		driver.quit();
	}
	
}
