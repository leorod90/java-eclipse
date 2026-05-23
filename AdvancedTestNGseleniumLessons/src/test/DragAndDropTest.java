package test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class DragAndDropTest {

	@Test
	public void validateDragAndDrop() throws InterruptedException {

		System.setProperty("webdriver.chrome.driver", "C:\\New ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		// Give your implicit wait and page load:
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15));
		// Call the URL:
		driver.get("https://jqueryui.com/droppable/");

		driver.switchTo().frame(0);

		WebElement drag = driver.findElement(By.id("draggable"));
		WebElement drop = driver.findElement(By.id("droppable"));

		Thread.sleep(2000); // gives you time to see the action

		Actions act = new Actions(driver);
		act.clickAndHold(drag).moveToElement(drop).build().perform(); // method chaining
		Thread.sleep(1000);
		driver.close();
	}

}
