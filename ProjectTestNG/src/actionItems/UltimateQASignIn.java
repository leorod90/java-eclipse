package actionItems;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class UltimateQASignIn {

	WebDriver driver;
	@BeforeTest
	public void openBrowser() {
		System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
		driver = new ChromeDriver();
	}
	@BeforeClass
	public void openURL() {
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://courses.ultimateqa.com/users/sign_in");
	}
	@Test(enabled = true, priority = 1, description = "testing email", testName = "Functional")
	public void emailSignUp() {
		driver.findElement(By.name("user[email]")).sendKeys("sharmaema@testmail.com");
		System.out.println("User populated email field.");
	}
	@Test(enabled = true, priority = 2, description = "testing password", testName = "Functional")
	public void password() {
		driver.findElement(By.name("user[password]")).sendKeys("testpass123");
		System.out.println("User populated password field.");
	}
	@Test(enabled = true, priority = 3, description = "testing clicking on remember me", testName = "Functional")
	public void rememberMe() {
		driver.findElement(By.id("user[remember_me]")).click();
		System.out.println("User populated 'remember me' field.");
	}
	@Test(enabled = true, priority = 4, description = "testing click on sign in", testName = "Functional")
	public void clickSignIn() {
		driver.findElement(By.xpath("//input[@value='Sign in']")).click();
		System.out.println("User clicked on sign in button.");
	}	
	
}



