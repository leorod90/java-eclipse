package lesson13;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

/** this class will show you how to hover over a tab with multiple items
 * listed below it. You will be able to mouse over the tab and see the 
 * options pop up */

 public class HoverOver {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.mortgagecalculator.org/");
		Thread.sleep(3000);
		
		WebElement rates = driver.findElement(By.linkText("Rates"));
		
		//telling the web driver to move to that element and build and perform the action
		Actions act = new Actions(driver);
		act.moveToElement(rates).build().perform();
		
		Thread.sleep(3000);
		driver.quit();
	}

}
