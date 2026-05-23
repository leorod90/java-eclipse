package lesson8;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassNameTagName {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver","C:\\ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver(); //opening chrome browser
		driver.manage().window().maximize(); //browser maximized
		
		//opening the url
		driver.get("http://automationpractice.com/index.php");
		
		//image slide animation on website- variable 'int' since we're looking for a number
		int sliders = driver.findElements(By.className("homeslider-description")).size();
		System.out.println("Number of sliders on home page are: "+sliders);
		
		//counting number of links on a page (int)
		int links = driver.findElements(By.tagName("a")).size();
		System.out.println("Number of links on this page are: "+links);
		
		driver.quit();
		
	}
}
