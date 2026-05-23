package handlingWebElements;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class TestRelativeLocators {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C:\\New ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoqa.com/automation-practice-form");
		
/**Relative locators above: */
		//driver.findElement(By.id("dateOfBirthInput"));
		WebElement above = driver.findElement(RelativeLocator
				.with(By.xpath("//input[@placeholder='Mobile Number']"))
				.above(By.id("dateOfBirthInput")));
		
		above.sendKeys("+12345679834");
		
//Destination:
//input[@id='hobbies-checkbox-2']
//div[contains(@class, 'subjects-auto-complete__value-contai')]
		
		WebElement below = driver.findElement(RelativeLocator
			.with(By.xpath("//div[starts-with(@class, 'subjects-auto-complete__value')]"))
			.below(By.id("dateOfBirthInput")));
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(30))
				.pollingEvery(Duration.ofSeconds(5))
				.ignoring(ElementNotInteractableException.class);
		wait.until(ExpectedConditions.elementToBeClickable(below)).sendKeys("below");
	}

}
