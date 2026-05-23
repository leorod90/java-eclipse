package lesson11;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scrolling {

	public static void main(String[] args) {
		WebDriver driver = null;
		try {
			System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get("https://www.target.com/");
			
			WebElement object = driver.findElement(By.xpath("//span[contains(text(),'New & now')]"));

			
//			"//*[@id=\"pageBodyContainer\"]/div[1]/div/div[7]/div/div[1]/h2/span")); //copy xpath right click
			
			JavascriptExecutor js = (JavascriptExecutor)driver;
			
			//scroll down
//			js.executeScript("window.scrollBy(0,1200");
//			Thread.sleep(3000);
			//scroll up
//			js.executeScript("window.scrollBy(0,-1200");
//			Thread.sleep(3000);
			
			//scrolling up to 'new and now' (specific point)
			js.executeScript("arguments[0].scrollIntoView()", object);
			Thread.sleep(7000);

			//scrolling to the height of the script (scrolling down)
			js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
			Thread.sleep(7000);

			
		}catch(Exception e) {
			
		}finally {
			driver.quit();
		}
		
		
	}

}
