package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import static org.openqa.selenium.locators.RelativeLocator.*;

public class RelativeLocators {

	public static void main(String[] args) throws InterruptedException {

		// file:///C:/Users/Sharma/Downloads/selenium_demo_page.html
		System.out.println("----- Learning Relative Locators -----");
		
		//Save it as a file path to use below:
		String filePath = "file:///C:/Users/Sharma/Downloads/selenium_demo_page.html";
		
		WebDriver driver = new ChromeDriver(); //Open the browser
		driver.manage().window().maximize(); //Maximize the window
		driver.get(filePath); //This method accepts a string, pass filePath
		
		//Identify the username field:
		WebElement userName = driver.findElement(By.id("username"));
		//Send keys in username field:
		userName.sendKeys("Test123");
		
		//Identify password field:
		WebElement enterPassword = driver.findElement(By.name("user_password"));
		//Send Keys in password field:
		enterPassword.sendKeys("abc123");
		
		Thread.sleep(2000); //throw declaration
		
		//Remove entry from the username field:
		userName.clear();
		
		//Identify Login Button:
		WebElement loginBtn = driver.findElement(By.xpath("//button[@id='loginButton']"));
		//Click on login button:
		loginBtn.click();
		
		
		
		
		/* Relative Locators: 5
		 * above(WebElement); below(WebElement); near(WebElement); 
		 * toRightOf(WebElement); toLeftOf(WebElement); */
		
		//Identify password field using locators:
		//Since it's a web element you can save it under a variable:
//		WebElement enterPassword = driver.findElement(By.name("user_password"));
		//Using Relative Locators: with() is a method we are using
//		WebElement enterUsername = driver.findElement(with(By.tagName("input")).above(enterPassword)); 
		
	}

}
