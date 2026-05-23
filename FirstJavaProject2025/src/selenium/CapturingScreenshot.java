package selenium;

import java.io.File;
import java.time.Duration;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class CapturingScreenshot {

	public static void main(String[] args) throws InterruptedException {

		System.out.println("--- Capturing screenshot ---");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		driver.get("https://www.sephora.com/");
		driver.get("https://www.blizzard.com/en-us/");
		Thread.sleep(2000);		
		String filePath = "screenshot/image.png";
		//Capture screenshot:
		takeScreenshot(driver, filePath);
		Thread.sleep(1000);
		driver.quit();
	}
	
	//Create a new method outside of the main method:
	//This helper method will be able to capture a screenshot when called.
	public static void takeScreenshot(WebDriver driver, String filePath) {
	
		//Import 'File' ctrl+space from java.io
		File destFile = new File(filePath);
		//Cast WebDriver to TakesScreenshot interface
		TakesScreenshot ts = (TakesScreenshot)driver; //type 'TakesScreenshot' and press ctrl+space
		File src = ts.getScreenshotAs(OutputType.FILE); //Giving us a file and needs to be saved
		try {
			Files.copy(src, destFile);
		} catch (java.io.IOException e) {
			e.printStackTrace();
		}
		System.out.println("Screenshot captured. Please refresh your project.");
	}
		
}


