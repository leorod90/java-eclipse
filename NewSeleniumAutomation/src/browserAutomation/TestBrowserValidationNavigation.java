package browserAutomation;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestBrowserValidationNavigation {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver", "C:\\New ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.saucedemo.com/");
		
//Get Title:		
		String pageTitle = driver.getTitle();
		System.out.println("The title of the page is: " + pageTitle);
		
//Get current Url:
		String currentUrl = driver.getCurrentUrl();
		System.out.println("The url of the page: " + currentUrl);
		Thread.sleep(1000);
		
//Opening more Url's:		
		driver.get("https://demoqa.com/automation-practice-form");
		Thread.sleep(1000);
		driver.get("https://www.google.com/");
		Thread.sleep(1000);
		driver.navigate().back(); //takes you one step back
		driver.navigate().refresh(); //refreshes the page
		driver.navigate().forward(); //allows you to go one step forward
		//driver.close(); //will close the current browser/ tab
		driver.quit(); //closes everything
	}

}
