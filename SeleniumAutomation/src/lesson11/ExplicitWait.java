package lesson11;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://www.google.com/");
		
		driver.findElement(By.name("q")).sendKeys("scrolltest" + Keys.ENTER); 
		
		WebElement firstLink = new WebDriverWait(driver,Duration.ofSeconds(15)).
		until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("(//a/h3)[1]")))); //split into 2 lines for ease of viewing
		firstLink.click();
		
		System.out.println("Hurrah!! It worked.");
		
		Thread.sleep(3000);
		driver.close();
	}
}