package handlingWebElements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestLinks {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C:\\New ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15));
		driver.get("https://www.google.com/");
		
		WebElement gmailLink = driver.findElement(By.linkText("Gmail"));
		boolean status = gmailLink.isDisplayed();
		System.out.println("Gmail link is displayed: " + status);
		status = gmailLink.isEnabled(); //checking enabled status
		System.out.println("Gmail link is enabled: " + status); //printing enabled status
		
		String linkName = gmailLink.getText(); //getting the name of the link
		System.out.println("The link name is: " + linkName); //printing the name of the link
		
		gmailLink.click(); //clicking on the link being tested-- new landing page
		
		System.out.println(driver.getTitle()); //prints the title of the new landing page
		System.out.println(driver.getCurrentUrl()); //prints the URL of new landing pg
		
		driver.quit();
	}

}
