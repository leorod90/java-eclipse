package test;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ScrollingTest {

	@Test
	public void doScrolling() throws InterruptedException {

		System.setProperty("webdriver.chrome.driver", "C:\\New ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://www.target.com/");
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

		// *Look into HoverOverTest for explanation:
		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("window.scrollTo(0,1500)");
		Thread.sleep(1000);
		js.executeScript("window.scrollBy(0,1500)");
		Thread.sleep(1000);
		js.executeScript("window.scrollBy(0,-1500)"); // negative to scroll up
		Thread.sleep(1000);
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");

	}

}
