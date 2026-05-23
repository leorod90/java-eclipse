package lesson12;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBox {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoqa.com/checkbox");
		
		WebElement home = driver.findElement(By.xpath("//span[@class='rct-title']"));
		boolean status = home.isDisplayed();
		System.out.println("Displayed status is: " + status); //true
		
		status = home.isEnabled(); //since it was already declared as boolean you dont have to do it again
		System.out.println("Enabled status is: " + status); //true

		//not selected/ checked yet
		status = home.isSelected();
		System.out.println("Selected status is: " + status); //false 
		Thread.sleep(3000);
		
		home.click();
		Thread.sleep(5000);
		
		//now enabling/ selecting checkbox
		status = home.isEnabled();
		System.out.println("Selected status is: " + status); //true
		Thread.sleep(3000);
		
		//now unselecting
		home.click();
		
		//closing the application
		Thread.sleep(3000);
		driver.quit(); 


		
	}

}
