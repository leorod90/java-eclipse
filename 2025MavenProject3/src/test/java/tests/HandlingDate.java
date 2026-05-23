package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingDate {

	public static void main(String[] args) throws Exception {

		System.out.println("--- Starting advanced Selenium interaction demo ---");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Creating a reference of the Interface JavascriptExecutor:
		JavascriptExecutor js = (JavascriptExecutor) driver; //Typecast it
		
		System.out.println("\n--- Demonstration handling date ---");
		//Launch the application:
		driver.get("https://formy-project.herokuapp.com/datepicker");
		System.out.println("Navigated to Scroll page: " + driver.getCurrentUrl());
		Thread.sleep(2000); //throws exception
		
		//Locate the date field:
		WebElement dateField = driver.findElement(By.id("datepicker"));
		
		//Directly sending keys and adding a date in the field:
		System.out.println("Attempting to send keys to the date field.");
		dateField.sendKeys("7/20/2025");
		dateField.sendKeys(Keys.ENTER);
		System.out.println("Date entered vis sendKeys: 7/20/25");
		Thread.sleep(2000);
		
		//Clearing the field for further use:
		dateField.clear();
		
		System.out.println("\n --- Demonstrating clicking through Date Picker UI ---");
		dateField.click();
		Thread.sleep(2000);
		
		//Click on 'Next Month' button:
		WebElement nextMonthButton = driver.findElement(By.cssSelector("th.next"));
		nextMonthButton.click();
		System.out.println("Clicked on the next month button.");
		Thread.sleep(1000);
		
		//Click on a new date on the new month:
		WebElement day20 = driver.findElement(By.xpath("//td[text()='20']"));
		day20.click();
		System.out.println("Selected day 20 from the calendar.");
		Thread.sleep(2000);
		System.out.println("Date field value after UI selection: " + dateField.getAttribute("value"));
		dateField.clear();
		
		//Input a value using JavascriptExecutor:
		System.out.println("\n --- Setting date via JavascriptExecutor ---");
		
		String dateToSet = "12/25/2025";
		js.executeScript("arguments[0].value='" + dateToSet + "';", dateField);
		System.out.println("Date set via js: " + dateToSet);
		System.out.println("Date field value after JS execution: " + dateField.getAttribute("value"));
	}

}
