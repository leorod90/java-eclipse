package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsGoogleSearch {

	public static void main(String[] args) throws InterruptedException {

		//In the main method declare your driver variable:
		WebDriver driver = null;

		//Implement your try/catch here:
		try {
		driver = new ChromeDriver();	
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		Thread.sleep(1000);
		
		//Save it under a variable:
		WebElement searchBar = driver.findElement(By.name("q"));
		String tagName = searchBar.getTagName();
		String nameValue = searchBar.getAttribute("name");
		
		//Printing the values captured in the previous lines:
		System.out.println("Search bar's attribute is: " + tagName + " and name attribute value is: " + nameValue);
		//Capture the Page title and current URL:
		System.out.println("The title of the page is: " + driver.getTitle());
		System.out.println("The URL is: " + driver.getCurrentUrl());
		
		} catch (Exception e) {
			System.out.println("Some error occured. Check your script.");
		} finally {
			if(driver != null) {
				driver.quit();
			}
			System.out.println("Test is complete!");
		}
		
		
	}

}
