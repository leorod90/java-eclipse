package lesson13;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://jqueryui.com/droppable/");
		
		//xpath copied from chropath
		driver.switchTo().frame(driver.findElement(By.xpath(
		"//body/div[@id='container']/div[@id='content-wrapper']/div[1]/div[1]/iframe[1]"))); 
		Thread.sleep(3000);
		WebElement draggable = driver.findElement(By.id("draggable"));
		WebElement droppable = driver.findElement(By.id("droppable"));

		/**import Actions (plural) from selenium, create a variable and apply clickAndHold 
		 * Put it in the parameters, from draggable to droppable.
		 * Then use the two methods of building and performing. It builds the action and performs it. */
		Actions drag = new Actions(driver);
		drag.clickAndHold(draggable).moveToElement(droppable).build().perform();
		
		Thread.sleep(3000);
		driver.quit();
	}
}
