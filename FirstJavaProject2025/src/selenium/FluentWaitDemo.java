package selenium;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class FluentWaitDemo {

	public static void main(String[] args) throws InterruptedException {

		System.out.println("--- Learning Fluent Wait ---");
		WebDriver driver = new ChromeDriver(); 
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		String pageTitle = driver.getTitle(); 
		System.out.println("Title of the google page is: " + pageTitle);	
		
		//Create a fluent wait instance:
		//Wait is an interface, import it and make an object out of fluentWait
		Wait<WebDriver> fluentWait = new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(25))
				.pollingEvery(Duration.ofSeconds(2))
				.ignoring(NoSuchElementException.class)
				;
		//Import 'new Function<>' from java.util
		WebElement element = fluentWait.until(new Function<WebDriver, WebElement>(){
			public WebElement apply(WebDriver driver) {
				return driver.findElement(By.id("APjFqb"));
			}
		});
		
		//You can write the above code from web element in one line:
//		WebElement element1 = fluentWait.until(driver -> driver.findElement(By.name("q")));
		
		element.sendKeys("Prosmart", Keys.ENTER);
		Thread.sleep(2000);
		
		pageTitle = driver.getTitle();
		System.out.println("Title of the new page is: " + pageTitle);	
		driver.quit();
	}

}
