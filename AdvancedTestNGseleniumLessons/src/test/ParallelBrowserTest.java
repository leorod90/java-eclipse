package test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParallelBrowserTest {
	WebDriver driver;

	@Parameters("browser")
	@Test
	public void validateTitle(String brsr) {

		if (brsr.equalsIgnoreCase("chrome")) {
			System.setProperty("webdriver.chrome.driver", "C:\\New ProSmart Tools\\chromedriver.exe");
			driver = new ChromeDriver();
		} else if (brsr.equalsIgnoreCase("edge")) {
			System.setProperty("webdriver.edge.driver", "C:\\New ProSmart Tools\\msedgedriver.exe");
			driver = new EdgeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://www.saucedemo.com/");

		String expectedTitle = "Swag Labs";
		String actualTitle = driver.getTitle();
		Assert.assertEquals(actualTitle, expectedTitle);

//		driver.close();
	}
}
