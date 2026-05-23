package lesson8;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IdNameLinkText {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver","C:\\ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver(); //opening chrome browser
		driver.manage().window().maximize(); //browser maximized
		
		//opening the url
		driver.get("http://automationpractice.com/index.php");
		
		//saving the webElement under a variable -> ex: searchBox
// 		WebElement searchBox = driver.findElement(By.id("search_query_top")); //capturing with the help of id, receive from inspected website
		
		//using name locator
		driver.findElement(By.name("search_query"));
		WebElement searchBox = driver.findElement(By.name("search_query"));
		
		searchBox.sendKeys("T-shirts"); //calling the variable and passing a value, puts t shirt in search box
		
		WebElement searchButton = driver.findElement(By.name("submit_search"));
		searchButton.click(); // clicks on t shirt in search box
		
		
		//using linkText- clicking on chiffon dress after t shirt result
//		WebElement chiffon = driver.findElement(By.linkText("Printed Chiffon Dress")); 
//		chiffon.click();
		
		WebElement chiffon = driver.findElement(By.partialLinkText("Chiffon Dress")); 
		chiffon.click();
		
	
	}
	

}
