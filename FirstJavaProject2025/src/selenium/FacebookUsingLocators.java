package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookUsingLocators {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		//Use 'name' locator to click on the field and enter a value onto email/ phone number field:
//		driver.findElement(By.name("email")).sendKeys("3472879898");
		
		//Use 'id' locator:
		driver.findElement(By.id("email")).sendKeys("6437654545");
		
		
	}

}
