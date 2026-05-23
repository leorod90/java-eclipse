package selenium;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingWindows {

	public static void main(String[] args) throws InterruptedException {

		System.out.println("--- Handling multiple Windows/Tabs ---");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://the-internet.herokuapp.com/windows");
		Thread.sleep(2000);
		
		//Get the handle of the current tab/window with a method
		//Save it as a String datatype:
		String parentWindowHandle = driver.getWindowHandle();
		System.out.println("Parent window handle: " + parentWindowHandle);
		
		//Click on the link that opens a new tab:
		System.out.println("Clicking on 'Click Here' link.");
		//Use link text to locate the click here button and perform the click action
		driver.findElement(By.linkText("Click Here")).click(); //will open up a new tab
		Thread.sleep(1000);
	
		//Get all window handles: Handles(); is plural, set of string- Import from Java.util
		Set<String> allWindowHandles = driver.getWindowHandles();
		System.out.println("Total windows open: " + allWindowHandles.size());
		
		//Iterate through all the window handles to find the new window:
		String newWindowHandle = null; //intial value
		//Use an enhanced for loop to perform certain actions:
		for(String handle:allWindowHandles) { //the loop
			if(!handle.equals(parentWindowHandle)) { //conditional statement
				newWindowHandle = handle;
				break;
			} 
			
		}
		
		//Switch to new window:
		if(newWindowHandle != null) {
			driver.switchTo().window(newWindowHandle);
			System.out.println("Switched to new Window Handle: " + newWindowHandle);
		}
		
		//Perform one action on the new window:
		WebElement textOnNewWindow = driver.findElement(By.tagName("h3"));
		System.out.println("Text in the new Window: " + textOnNewWindow.getText());
		Thread.sleep(1000);
		
		//Close the new window:
		driver.close(); //driver.quit()-closes all windows and browser so the next lines of code would not run.
		System.out.println("Closed the new window.");
		
		//Switch back to the parent tab:
		driver.switchTo().window(parentWindowHandle);
		System.out.println("Parent window title: " + driver.getTitle());
		driver.close();
		System.out.println("Closed everything.");
	}

}
