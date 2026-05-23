package test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest {

	@Test(dataProvider = "getData")
	public void loginValidation(String uName, String pass) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver", "C:\\New ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver(); // webdriver is an interface, new is to create an obj
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); // global wait

		driver.get("https://www.saucedemo.com/"); // launching AUT-- application under test

		WebElement userName = driver.findElement(By.id("user-name"));
		WebElement passWord = driver.findElement(By.id("password"));
		WebElement loginBtn = driver.findElement(By.id("login-button"));

		userName.sendKeys(uName); // inserting username-- passing variable, declare above line 15
		passWord.sendKeys(pass); // inserting password
		loginBtn.click(); // clicking on login button

		if (uName.equalsIgnoreCase("standard_user")) {
			Thread.sleep(1000);
			String expectedUrl = "https://www.saucedemo.com/inventory.html";
			String actualUrl = driver.getCurrentUrl();
			Assert.assertEquals(actualUrl, expectedUrl);
		} else if (uName.equalsIgnoreCase("locked_out_user")) {
			Thread.sleep(1000);
			Assert.assertTrue(driver.findElement(By.xpath("//h3")).isDisplayed());
		} else if (uName.equalsIgnoreCase("problem_user")) {
			Thread.sleep(1000);
			String expectedUrl = "https://www.saucedemo.com/inventory.html";
			String actualUrl = driver.getCurrentUrl();
			Assert.assertEquals(actualUrl, expectedUrl);
		}
		if (uName.equalsIgnoreCase("performance_glitch_user")) {
			Thread.sleep(2000);
			String expectedUrl = "https://www.saucedemo.com/inventory.html";
			String actualUrl = driver.getCurrentUrl();
			Assert.assertEquals(actualUrl, expectedUrl);
		}

		driver.close();

	}

	@DataProvider
	public Object[][] getData() {
		Object[][] data = { { "standard_user", "secret_sauce" }, { "locked_out_user", "secret_sauce" },
				{ "problem_user", "secret_sauce" }, { "performance_glitch_user", "secret_sauce" } };
		return data;

//Visually showing the 2d array from above:
//		Object[][] data = new Object [4][2];
//		data[0][0] = "standard_user";
//		data[0][1] = "secret_sauce";

	}

}