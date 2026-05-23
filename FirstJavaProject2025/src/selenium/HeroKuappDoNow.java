package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HeroKuappDoNow {

/**Do Now: Launch browser, maximize screen.
 * Navigate to website, fill in your first name, last name
 * Select '5-9' years of experience and click on the Submit button.
 * Implicit wait set to 5 seconds
 * Browser and driver process terminated. */

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver(); //Launch browser
		driver.manage().window().maximize(); //Maximize screen
		driver.get("https://formy-project.herokuapp.com/form"); //Navigate to website
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.findElement(By.id("first-name")).sendKeys("Sharma"); //First Name
		driver.findElement(By.id("last-name")).sendKeys("Ema"); //Last Name
	
	//Find the dropdown menu and create an object out of it:
	WebElement experienceDropdown =	driver.findElement(By.id("select-menu"));
	
	Select select = new Select(experienceDropdown);
	select.selectByValue("3"); //Select '5-9' years of experience
	System.out.println("Selected 5-9 years of experience.");
	Thread.sleep(2000);
	
	driver.quit();
		
		
	}

}
