package demo;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class BrowserTest {
	
	@Test
	public void chromeTest() throws InterruptedException {
	WebDriver driver; //An instance variable that can be reused across methods.

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.google.com/");
		Thread.sleep(1000);
		System.out.println("ChromeTest is successful on thread >> " + Thread.currentThread().getId());
		driver.close();
	}
	
	@Test
	public void edgeTest() throws InterruptedException {
	WebDriver driver; 

		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.selenium.dev/");
		Thread.sleep(1000);
		System.out.println("EdgeTest is successful on thread >> " + Thread.currentThread().getId());
		driver.close();
	}
	
	@Test
	public void firefoxTest() throws InterruptedException {
	WebDriver driver; 

		driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com/");
		Thread.sleep(1000);
		System.out.println("FirefoxTest is successful on thread >> " + Thread.currentThread().getId());
		driver.close();
	}
	
}
