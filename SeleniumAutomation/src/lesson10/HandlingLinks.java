package lesson10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingLinks {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.google.com/");
		WebElement link = driver.findElement(By.linkText("Gmail"));
		
		//whether it is displayed or not
		boolean status = link.isDisplayed();
		System.out.println("Displayed status is: " + status); //printing for your console output
		
		//testing if displayed or not
		status = link.isEnabled(); //do not need to write boolean since its the same variable and has already been declared
		System.out.println("Enabled status is: " + status); //will reflect the enabled condition (clickable)
		
		//capture link name
		String linkName = link.getText();
		System.out.println("The link name is: " + linkName);
		
		//click on link
		link.click(); //link is web element not linkName which is a variable
		Thread.sleep(3000); //not required, demo purpose
		driver.quit();
	}

}
