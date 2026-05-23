package handlingWebElements;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class TestImplicitWait {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C:\\New ProSmart Tools\\chromedriver.exe");

		ChromeDriver driver = new ChromeDriver(); //create an object of chrome driver class
		driver.manage().window().maximize(); //maximize window -- method chaining
		
/** IMPLICIT WAIT- works implicitly on all the web elements on a particular screen
Do it once and it is applicable for all the web elements. Don't have to repeat them. */
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://accounts.google.com/"); //open gmail
		
		// Create a variable emailPhone and locate web element:
		// WebElement emailPhone = driver.findElement(By.id("identifierId")); 
		// emailPhone.sendKeys("test@tmail.com");
		
		//Can condense the above commented out code into one line:
		driver.findElement(By.id("identifierId")).sendKeys("test@gmail.com"); //email field
		//click next button, verify by sending text, click next button
		driver.findElement(By.xpath("//*[@id=\"identifierNext\"]/div/button/span")).click(); 
		driver.findElement(By.name("ca")).sendKeys("ProSmart"); 
		driver.findElement(By.xpath("//*[@id=\"identifierNext\"]/div/button/span")).click();
		
/** EXPLICIT WAIT- works on a specific web-element for a sepecific purpose (clickable)
The class is webdriverwait and save it under a variable 'wait' */
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		//wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"identifierNext\"]/div/button/span"))).click();
	
/**FLUENT WAIT- You can add custom text*/
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
		.withTimeout(Duration.ofSeconds(30))
		.pollingEvery(Duration.ofSeconds(5))
		.withMessage("Timed out as the element was not found")
		.ignoring(NoSuchElementException.class);
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"identifierNext\"]/div/button/span"))).click();
	}

}
