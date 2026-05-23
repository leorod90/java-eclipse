package browserAutomation;

import org.openqa.selenium.chrome.ChromeDriver;

public class OpenInChrome {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C:\\New ProSmart Tools\\chromedriver.exe");

//Creating an object of ChromeDriver class:
		ChromeDriver driver = new ChromeDriver();
//Maximize the screen using method chaining:
		driver.manage().window().maximize();
//Launch a URL:
		driver.get("https://www.google.com/");
//		driver.get("https://www.facebook.com/");
//		driver.get("https://accounts.google.com/");
	}

}
