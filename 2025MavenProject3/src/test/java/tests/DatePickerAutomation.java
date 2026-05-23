package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DatePickerAutomation {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));		
		driver.get("https://www.globalsqa.com/demo-site/datepicker/");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(12));
		WebElement myFrame = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("iframe.demo-frame")));
		driver.switchTo().frame(myFrame);
		String dateToSelect = "25-November-2025";
		
		//Call the method:
		selectDate(driver, dateToSelect);
		Thread.sleep(2000);
		driver.quit();
	}
	
	//Create a method outside of the main methid to select a date: 
	//It will accept two parameters.
	public static void selectDate(WebDriver driver, String date) {
		String[] parts = date.split("-");
		String day = parts[0];
		String month = parts[1];
		String year = parts[2];
		
		//Open the calendar: You need to click on the date field to open the calendar
		driver.findElement(By.id("datepicker")).click();
		
		//Navigate to the correct year and month:
		while(true) {
		String displayedMonthYear =	driver.findElement(By.className("ui-datepicker-title")).getText();
		if(displayedMonthYear.contains(month) && displayedMonthYear.contains(year)) {
			break;
			}
		driver.findElement(By.cssSelector(".ui-datepicker-next")).click();
		}
		
		//Select the day:
		driver.findElement(By.xpath("//a[text()='"+day +"']")).click();
	}

}
