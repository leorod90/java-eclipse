package handlingWebElements;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestTextErrorMessagePopUp {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver", "C:\\New ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15));
		driver.get("http://gcreddy.com/project/admin/login.php/");
		
		//Copyright text on screen:
		WebElement footerText = driver.findElement(By.xpath("//td[contains(text(), 'Copyright © 2000-2022')]"));
		System.out.println(footerText.getText());
		
		//Clicking on login button:
		driver.findElement(By.className("ui-button-text")).click(); //no login info- gives error
		
		//Error Message:
		WebElement errorMessage = driver.findElement(By.className("messageStackError"));
		String message = errorMessage.getText();
		System.out.println("The error message is: " + message);
		
		//Navigating to new website, handle the ALERT:
		driver.navigate().to("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.findElement(By.name("proceed")).click(); //generating alert by clicking on sign in
		Thread.sleep(1000);
		
		//Switching to focus on alert:
		Alert popUp = driver.switchTo().alert(); 
		Thread.sleep(1000);
		System.out.println(popUp.getText()); //capturing alert message
		popUp.accept(); //accepting the alert
		Thread.sleep(1500);
		
		driver.quit(); //close browser
	}

}
