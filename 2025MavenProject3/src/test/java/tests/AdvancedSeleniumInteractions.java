package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AdvancedSeleniumInteractions {

	public static void main(String[] args) throws Exception {

		System.out.println("--- Starting advanced Selenium interaction demo ---");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Creating a reference of the Interface JavascriptExecutor:
		JavascriptExecutor js = (JavascriptExecutor) driver; //Typecast it
		
		System.out.println("\n--- Demonstration scrolling ---");
		
		//Launch the application:
		driver.get("https://testpages.eviltester.com/styled/index.html");
		System.out.println("Navigated to Scroll page: " + driver.getCurrentUrl());
		Thread.sleep(2000); //throws exception
		
		//1. Scrolling to a specfific element on the page:
		WebElement challenges = driver.findElement(By.xpath("//h2[text()='Challenges']"));
		System.out.println("\n --- Scrolling to Challenges field --- ");
		js.executeScript("arguments[0].scrollIntoView(true);", challenges); //Specific element use scrollIntoView();
		Thread.sleep(1000);
		System.out.println("Completed scrolling upto at Challenges Field.");
	
		//2. Scrolling to the bottom of the page:
		System.out.println("\n --- Scrolling to the bottom of the page ---");
		//ScrollHeight method will scroll all the way down:
		js.executeScript("window.scrollTo(0, document.body.scrollHeight)"); //pass x,y coordinates
		System.out.println("Completed scrolling to the bottom of the page.");
		Thread.sleep(2000);

		//3. Scroll to the top of the page:
		System.out.println("\n --- Scrolling to the top of the page ---");
		js.executeScript("window.scrollTo(0,0)");
		System.out.println("At the top of the page.");
		Thread.sleep(2000);
		
		//4. Scroll by a specific number of pixels:
		System.out.println("\n --- Scrolling by number of pixels ---");
		js.executeScript("window.scrollBy(0,500)"); //Specific pixel you have to use scrollBy
		System.out.println("At the 500th pixels.");
		Thread.sleep(2000);
	}

}
