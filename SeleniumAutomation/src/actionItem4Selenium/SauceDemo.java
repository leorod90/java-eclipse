package actionItem4Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SauceDemo {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		// launch website and print title & URL
		driver.get("https://www.saucedemo.com/");
		String pageTitle = driver.getTitle();
		String pageURL = driver.getCurrentUrl();
		System.out.println(pageTitle);
		System.out.println(pageURL);

		// calling the variable for username
		driver.findElement(By.name("user-name"));
		WebElement loginUser = driver.findElement(By.name("user-name"));
		loginUser.sendKeys("standard_user");

		// calling the variable for password
		driver.findElement(By.name("password"));
		WebElement loginPass = driver.findElement(By.name("password"));
		loginPass.sendKeys("secret_sauce");

		// clicking log in button
		driver.findElement(By.id("login-button"));
		WebElement loginButton = driver.findElement(By.id("login-button"));
		loginButton.click();

		// opening dashboard log in page and printing current URL
		driver.get("https://www.saucedemo.com/inventory.html");
		String pageTitleNew = driver.getTitle();
		String pageURLNew = driver.getCurrentUrl();
		System.out.println(pageTitleNew);
		System.out.println(pageURLNew);

		// burger menu bar
		driver.findElement(By.id("react-burger-menu-btn"));
		WebElement burgerMenu = driver.findElement(By.id("react-burger-menu-btn"));
		burgerMenu.click();

		// log out
		driver.findElement(By.id("logout_sidebar_link"));
		WebElement logout = driver.findElement(By.id("logout_sidebar_link"));
		logout.click();

		// current URL after logging out
		driver.get("https://www.saucedemo.com/");
		String pageTitleEnd = driver.getTitle();
		String pageURLEnd = driver.getCurrentUrl();
		System.out.println(pageTitleEnd);
		System.out.println(pageURLEnd);
	}

}
