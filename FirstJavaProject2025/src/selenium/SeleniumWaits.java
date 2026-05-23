package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SeleniumWaits {

	public static void main(String[] args) {
		System.out.println("--- Learning WebDriver Waits ---");
		
		//There are 3 types of wait: implicit, explicit and fluent
		String filePath = "file:///C:/Users/Sharma/Downloads/selenium_demo_page.html";

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(filePath);
		//Implicit Wait:
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); //Method chaining
		
		//Click on dynamic element button:
		driver.findElement(By.id("triggerDynamicContent")).click();
		//The text we expect to see once it is clicked on:
		String expectedText = "Login Successful!";
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		
		//Using the ID locator on DOM to locate the message:
		WebElement successMsg = wait.until(ExpectedConditions.elementToBeClickable(By.id("successMessage"))); //conditionS plural, which is a class and not an interface
	
		//Verify success message/ pop-up: 		
		String actualText = successMsg.getText();
		System.out.println(actualText);
		
			if(actualText.equals(expectedText)) {
				System.out.println("Test passed.");
			} else {
				System.out.println("Test failed.");
			}
			
	}

}
