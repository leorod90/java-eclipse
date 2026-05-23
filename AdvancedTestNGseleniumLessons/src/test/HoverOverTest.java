package test;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

public class HoverOverTest {
	WebDriver driver; // declaring it globally so you can remove it in line 19
						// and can use it in multiple methods

	@Test
	public void doHoverOver() {

		System.setProperty("webdriver.chrome.driver", "C:\\New ProSmart Tools\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15));
		driver.get("https://www.mortgagecalculator.org/");

		WebElement mortgageCalcs = driver.findElement(By.xpath("//a[text()='Mortgage Calcs']"));
		Actions act = new Actions(driver); // create an object of actions class
		act.moveToElement(mortgageCalcs).perform(); // method chaining to perform actions

		HoverOverTest.captureScreenshot(driver);

		// If you want to click on anything after hovering over:
		// WebElement thirtyYear = driver.findElement(By.xpath("//a[text()='30 yr
		// Fixed']"));
		// thirtyYear.click();

	}

	public static void captureScreenshot(WebDriver driver) { // this one will get passed from the global variable

		// Cast your interface into a driver. (TakesScreenshot)driver;
		// Then save it under your variable 'ts'.
		// Then import the interface "TakesScreenshot"
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir") + "//Screenshots//image.png");
		try {
			FileHandler.copy(src, file); // import 'FileHandler' from SELENIUM -- will throw error so surround with
											// try/catch
			System.out.println("Screenshot is captured in the folder");
		} catch (IOException e) {
			System.out.println("Sorry, we are unable to capture screenshot");
			e.printStackTrace();
		}
	}

}
