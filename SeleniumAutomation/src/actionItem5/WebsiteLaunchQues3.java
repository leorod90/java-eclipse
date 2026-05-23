package actionItem5;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebsiteLaunchQues3 {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		//maximizing the window
		driver.manage().window().maximize();
		
		//launch website and print title & URL
		driver.get("https://www.instagram.com/");
		String pageTitle = driver.getTitle();
		String pageURL = driver.getCurrentUrl();
		System.out.println(pageTitle);
		System.out.println(pageURL); 

		
	}

}
