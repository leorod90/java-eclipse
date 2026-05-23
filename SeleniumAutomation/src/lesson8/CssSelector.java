package lesson8;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelector {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver","C:\\ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver(); //opening chrome browser
		driver.manage().window().maximize(); //browser maximized
		
		//opening the url
		driver.get("https://www.facebook.com/");
		
//		WebElement email = driver.findElement(By.cssSelector("#email")); //create your variable and then import web element
//		email.sendKeys("test@tmail.com"); //successfully passed down this test email
		
		//input [name=email]
		WebElement email = driver.findElement(By.cssSelector("input[name=email]"));
		email.sendKeys("test@tmail.com");
		
		//[dats-testid=royal_pass]
		WebElement pass = driver.findElement(By.cssSelector("[data-testid=royal_pass]"));
		pass.sendKeys("1234");
	
	}

}
