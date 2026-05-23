package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingIFrame {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		//Sometimes the iFrame takes time to load so add an imlicit wait:
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://the-internet.herokuapp.com/iframe");
		Thread.sleep(2000);
		
		//Switching to the frame:
		System.out.println("Switching to frame using ID");
		driver.switchTo().frame("mce_0_ifr");
		System.out.println("Text inside the frame: " + driver.findElement(By.xpath("//p[text()='Your content goes here.']")).getText());
		System.out.println("Captured the text from the frame.");
		
		//Switching back to the parent element:
		driver.switchTo().defaultContent(); 
		System.out.println("Switched back to the parent content.");
	
		driver.quit();
	
	}

}
