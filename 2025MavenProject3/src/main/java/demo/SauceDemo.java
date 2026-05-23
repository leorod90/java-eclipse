package demo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SauceDemo {
	
	//Create a method:
	@Test
	public void loginTest() {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://saucedemo.com/");
		
/**Pass a username, password, click on login and and land on the correct 
landing page and add a validation to know. */
		
		//Input Username:
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		
		//Input password:
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		
		//Click on 'Login' button:
//		driver.findElement(By.id("login-button")).click();
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
	
		//Landing Page validation:
		boolean displayedStatus = driver.findElement(By.xpath("//div[text()='Swag Labs']")).isDisplayed();
		Assert.assertTrue(displayedStatus);
		
		//Logout Process:
		driver.findElement(By.xpath("//button[text()='Open Menu']")).click();
		driver.findElement(By.xpath("//a[text()='Logout']")).click();
		driver.quit();
	
	
	}

}
