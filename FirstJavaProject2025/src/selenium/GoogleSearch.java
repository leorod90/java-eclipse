package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSearch {

	public static void main(String[] args) {

/** Assignment: Go to google homepage and search for ProSmart.
 * You need to be able to type ProSmart
 * The click on google search to search. */
		
		System.out.println("--- Searching on Google Homepage ---");
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		
		//Send keys into text field:
		driver.findElement(By.name("q")).sendKeys("ProSmart");
		driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
		
		
		//Click on google search button using xPath:
		//xPath syntax: //tagName[@Attribute='AttributeValue']
		//input[@value='Google Search']
//		driver.findElement(By.xpath("(//input[@name='btnK' and @class='gNO89b' and @value='Google Search'])[2]")).click();
		

	}

}
