package demo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataDrivenTestingDemo {
	
	@Test(dataProvider = "loginCredentials")
	public void loginTest(String username, String password) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://saucedemo.com/");
		
		//Login Steps:
		driver.findElement(By.id("user-name")).sendKeys(username);
		driver.findElement(By.id("password")).sendKeys(password);
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
	
		//Validation (to handles exceptions as well)
		boolean isLoginSuccessful; 	//Declare a variable
		try {
		isLoginSuccessful = driver.findElement(By.xpath("//div[text()='Swag Labs']")).isDisplayed();
		} catch(Exception e) {
			isLoginSuccessful = false;	
		}
		
		System.out.println("User: " + username + " | Login Success: " + isLoginSuccessful);
		Assert.assertTrue(isLoginSuccessful || username.equals("locked_out_user"), "Login validation failed for: " + username);
			
		//Logout Process:
		if(isLoginSuccessful) {
		driver.findElement(By.xpath("//button[text()='Open Menu']")).click();
		driver.findElement(By.xpath("//a[text()='Logout']")).click();
		}
		
		driver.quit();
	}

	@DataProvider (name = "loginCredentials")
	public Object[][] getLoginData() { //Return type is 'object' so it has to return something
		return new Object[][] {
			{"standard_user","secret_sauce"}, //First run
			{"locked_out_user","secret_sauce"}, //Second run
			{"problem_user","secret_sauce"} //Third run
		};		
	}
}

/**You need to tell your script where it needs to run this ^ so you go up
 * to public void and add it next to @Test then pass your username and 
 * password parameters that you can now use as variables in your code.*/
