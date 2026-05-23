package selenium;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) {
		
		System.out.println("---- Locators in Selenium ----");
		
		//Step 1: create and object of Chrome driver and import
		WebDriver driver = new ChromeDriver();
		
		//Step 2: Launch your website
		driver.manage().window().maximize();
		driver.get("https://www.google.com");
		
		/*Basic Locators: ID, name, className, tagName, linkText, partialLinkText
		 * Advanced Locators: cssSelector, xPath 
		 * Relative Locators: above(WebElement),
		 * below(WebElement),
		 * near(WebElement),
		 * toTheLeftOf(WebElement),
		 * toTheRightOf(WebElement)*/
		 
		// Step 3: Click on Images Using linkText
//		driver.findElement(By.linkText("Images")).click();
		
		/*Click on images using className:
		 * This will not work because the className is not distinct enough. 
		 * It will take the first element in the DOM with the same as 'gb_X' */
//		driver.findElement(By.className("gb_X")).click();
		
		//Capture all the links from the Google homepage:
		//Import list and web element
		List<WebElement> links = driver.findElements(By.tagName("a"));
		
		//Find out the number of links:
		int totalLinks = links.size();
		System.out.println("Total links on Google Homepage is: " + totalLinks);
		
	/** Assignment: save all the links in Map and print them in the console. */
		
		//Store elements in a LinkedHashMap with index as the key
		Map<String, WebElement> elementMap = new LinkedHashMap<>();
		
		//Declare an index:
		int index = 0;
		for(WebElement element:links) { //making a key
			String key = "Element_" + index;
			elementMap.put(key, element);
			index ++;
		}
		
		//Print all the keys and element text or attributes:
		for(Map.Entry<String, WebElement> entry: elementMap.entrySet()) {
			System.out.println(entry.getKey() + ": " + entry.getValue().getText()); //Should give you the web element
			System.out.println(entry.getKey() + ": " + entry.getValue().getAttribute("href"));
		}

	}

}
