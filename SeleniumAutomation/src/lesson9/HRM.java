package lesson9;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HRM {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://opensource-demo.orangehrmlive.com");
		
		//capturing url and title of the homepage
		String homeUrl = driver.getCurrentUrl();
		String homePageName = driver.getTitle();
		
		System.out.println("Home page url: " + homeUrl);
		System.out.println("Home page title: " + homePageName);
		
		//capturing the web elements under a variable
		WebElement userName = driver.findElement(By.name("txtUsername"));
		WebElement pass = driver.findElement(By.name("txtPassword"));
		WebElement login = driver.findElement(By.name("Submit"));
		
		//performing actions on the web elements
		userName.sendKeys("Admin");
		pass.sendKeys("admin123");
		login.click();
		
		//capturing the new Url and page name after logging in
		String welcomeUrl = driver.getCurrentUrl();
		String welcomePageName = driver.getTitle();
		
		System.out.println("Home page url: " + welcomeUrl);
		System.out.println("Home page title: " + welcomePageName);
		
		driver.quit();
	}
}