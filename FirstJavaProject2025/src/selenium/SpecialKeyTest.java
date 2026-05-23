package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SpecialKeyTest {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		//Identify the search bar field:
		WebElement searchBar = driver.findElement(By.name("q"));
		//Will send keys in google search and then will enter the keys:
		searchBar.sendKeys("Selenium", Keys.ENTER);
	}

}
