package lesson7;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserNavigation {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
		
		//opens a chrome browser
		WebDriver driver = new ChromeDriver(); //webDriver is an interface, ctrl + space and click from downbar
		//maximize the window
		driver.manage().window().maximize();
		
		//open a url
		driver.get("https://www.facebook.com/");
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30)); //timeout/ maximum 30 seconds till the page is loaded
		//capturing the title of the current page
		System.out.println("I am on >> "+driver.getTitle()+ " << page now!");
		
		driver.get("https://www.amazon.com/");
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30)); 
		System.out.println("I am on >> "+driver.getTitle()+ " << page now!");
		
		driver.get("https://www.chase.com/");
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30)); 
		System.out.println("I am on >> "+driver.getTitle()+ " << page now!");
		
	
		//using navigation buttons
		driver.navigate().back(); //take you back from the last open page, chase -> amazon
		System.out.println("I am on >> "+driver.getTitle()+ " << page now!");
		
		driver.navigate().back(); //amazon -> facebook
		System.out.println("I am on >> "+driver.getTitle()+ " << page now!");
		
		driver.navigate().forward(); //facebook -> amazon
		System.out.println("I am on >> "+driver.getTitle()+ " << page now!");
		
		//amazon page will get refreshed
		driver.navigate().refresh();
		System.out.println("I am on >> "+driver.getTitle()+ " << page now!");

		
		driver.navigate().forward(); //amazon -> chase
		System.out.println("I am on >> "+driver.getTitle()+ " << page now!");

		System.out.println("Hurrah !! It is working!! ");
		
		//close the browser
		driver.quit();

	}

}
