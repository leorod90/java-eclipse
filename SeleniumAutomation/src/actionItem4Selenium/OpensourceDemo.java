package actionItem4Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpensourceDemo {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver","C:\\ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		//launch website and print title & URL
		driver.get("https://opensource-demo.orangehrmlive.com/");
		String pageTitle = driver.getTitle();
		String pageURL = driver.getCurrentUrl();
		System.out.println(pageTitle);
		System.out.println(pageURL); 
		
		//calling the variable for admin
		driver.findElement(By.name("txtUsername"));
		WebElement loginUser = driver.findElement(By.name("txtUsername"));
		loginUser.sendKeys("Admin");
		
		//calling the variable for password
		driver.findElement(By.name("txtPassword"));
		WebElement loginPass = driver.findElement(By.name("txtPassword"));
		loginPass.sendKeys("admin123");
		
		//clicking log in button
		driver.findElement(By.id("btnLogin"));
		WebElement loginButton = driver.findElement(By.id("btnLogin"));
		loginButton.click();
		
		//opening dashboard log in page and printing current URL
		driver.get("https://opensource-demo.orangehrmlive.com/index.php/dashboard");
		String pageTitleNew = driver.getTitle();
		String pageURLNew = driver.getCurrentUrl();
		System.out.println(pageTitleNew);
		System.out.println(pageURLNew); 
		
		//welcome menu bar
		driver.findElement(By.id("welcome"));
		WebElement welcomeMenu = driver.findElement(By.id("welcome"));
		welcomeMenu.click();
		System.out.println("Welcome Paul"); 
		
		//log out
		driver.findElement(By.linkText("Logout"));
		WebElement logout = driver.findElement(By.linkText("Logout"));
		logout.click();
		
		//current URL after logging out
		//driver.get("https://opensource-demo.orangehrmlive.com/index.php/auth/login");
		//String pageTitleEnd = driver.getTitle();
		//String pageURLEnd = driver.getCurrentUrl();
		//System.out.println(pageTitleEnd);
		//System.out.println(pageURLEnd); 
	}

}
