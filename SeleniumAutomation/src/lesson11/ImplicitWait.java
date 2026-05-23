package lesson11;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitWait {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.google.com/");
		
		//passing the search item and pressing ENTER on the keyboard
		driver.findElement(By.name("q")).sendKeys("scrolltest" + Keys.ENTER); 
		
		// (//a/h3)[1] - pulled from inspecting and creating our custom xpath
		WebElement firstLink = driver.findElement(By.xpath("(//a/h3)[1]"));
		firstLink.click();
		
		System.out.println("Hurrah!! It worked.");
		
		Thread.sleep(3000);
		driver.close();
	}
}