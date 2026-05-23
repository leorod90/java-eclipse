package lesson12;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
/**Check Displayed status
 * Check Enabled status
 * Select an Item
 * Return items count */
 
public class DropDown {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://gcreddy.com/project/create_account.php");
		
		WebElement country = driver.findElement(By.name("country"));
		
		boolean status = country.isDisplayed();
		System.out.println("Displayed status is: " + status);
		
		status = country.isEnabled();
		System.out.println("Enabled status is: " + status);

		//import the "select" class, name the variable and pass the web element in ( )
		Select dropDown = new Select(country);
		
		dropDown.selectByVisibleText("United States");
		
		//import "list" class and declare a variable and then assign the value
		List<WebElement> myList = dropDown.getOptions();
		int myOptions = myList.size();
		System.out.println("Available options: " + myOptions); //240 countries in total
		
		//#223 out of the entire list of countries
		System.out.println("The attribute is: " + country.getAttribute("value"));
		
		driver.quit();
	}

}
