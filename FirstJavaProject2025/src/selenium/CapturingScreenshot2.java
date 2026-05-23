package selenium;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class CapturingScreenshot2 {

	public static void main(String[] args) throws InterruptedException {

		System.out.println("--- Capturing screenshot ---");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.sephora.com/");
		Thread.sleep(2000);		
		String filePath = "screenshot/Picture.png";
		//Capture screenshot:
		takeScreenshot(driver, filePath);
		Thread.sleep(1000);
		driver.quit();
	}
	
	public static void takeScreenshot(WebDriver driver, String filePath) {
		try {
			File destFile = new File(filePath);
			TakesScreenshot ts = (TakesScreenshot)driver;
			File src = ts.getScreenshotAs(OutputType.FILE);
			Files.copy(src, destFile);
			System.out.println("Screenshot captured. Please refresh your project.");
		} catch(IOException e) {
			System.out.println("Could not take screenshot!");
			e.printStackTrace();
		}
		
	}
	
	
		
}


