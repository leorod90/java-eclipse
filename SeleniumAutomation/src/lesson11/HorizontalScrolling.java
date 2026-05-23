package lesson11;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HorizontalScrolling {

	public static void main(String[] args) {
		WebDriver driver = null;
		try {
			System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://www.kwokyinmak.com/");
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20)); //allows your script to load the page

			Thread.sleep(8000);
			JavascriptExecutor js = (JavascriptExecutor)driver;
			//scroll right
			js.executeScript("window.scrollBy(1500,0");
			Thread.sleep(8000);
						
		}catch(Exception e) {
			e.printStackTrace(); //copies the exceptions and displays it in your console
			
		}finally {
			driver.quit();
		}
		
	}

}
