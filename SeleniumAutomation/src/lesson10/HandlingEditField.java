package lesson10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingEditField {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://gcreddy.com/project/admin/login.php");
		
		//driver.findElement(By.name("username"));
		WebElement userName = driver.findElement(By.name("username")); //capturing a web element by a variable
		
		//checking the displayed status
		boolean displayedStatus = userName.isDisplayed(); //boolean because true or false if it is displayed
		System.out.println("Displayed status is: " + displayedStatus);
		
		//checking the enabled status
		boolean enabledStatus = userName.isEnabled();
		System.out.println("Enabled status is: " + enabledStatus);
		
		//check the type of input
		String inputType = userName.getAttribute("type");
		System.out.println("Input type is: " + inputType);
		
		//passing value to the field
		userName.sendKeys("zyz123");
		Thread.sleep(3000); //not required, used for demo purpose, eroror pops "throw declaration"
		
		//capture the value
		String passedValue = userName.getAttribute("value");
		System.out.println("Passed value was: " + passedValue);
		
		//clear the field
		userName.clear(); //passed value will be cleared
		Thread.sleep(3000); //not required
		driver.quit();
	}

}
