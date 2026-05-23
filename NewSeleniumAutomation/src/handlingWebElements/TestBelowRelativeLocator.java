package handlingWebElements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.openqa.selenium.support.locators.RelativeLocator.*;

public class TestBelowRelativeLocator {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C:\\New ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.saucedemo.com/");
		
/**Desired -- //input[@placeholder='Password']
Relational element -- //input[@placeholder='Username'] */
		
		WebElement below = driver.findElement(with(By.xpath("//input[@placeholder='Password']"))
				.below(By.xpath("//input[@placeholder='Username']")));
		below.sendKeys("abc_123");
		
		
//		WebElement near = driver.findElement(RelativeLocator
//				.with(By.xpath("//input[@placeholder='Password']"))
//				.near(By.xpath("//input[@placeholder='Username']")));
//		near.sendKeys("abc_123");
		
		
//		WebElement rightOf = driver.findElement(RelativeLocator
//				.with(By.xpath("//input[@placeholder='Password']"))
//				.toRightOf(By.xpath("//input[@placeholder='Username']")));
//		rightOf.sendKeys("abc_123");
		
		
//		WebElement leftOf = driver.findElement(RelativeLocator
//				.with(By.xpath("//input[@placeholder='Password']"))
//				.toLeftOf(By.xpath("//input[@placeholder='Username']")));
//		leftOf.sendKeys("abc_123");
	}

}
