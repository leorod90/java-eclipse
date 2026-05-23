package lesson10;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingTextErrorMessagePopUp {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("http://gcreddy.com/project/admin/login.php");
		
		//capture the text from a screen and print
		String text = driver.findElement(By.className("smallText")).getText();
		System.out.println("The displayed text is: " + text);
		
		//clicking on the login button to generate error
		driver.findElement(By.className("ui-button-text")).click();
		
		//capturing and printing error message
		String errorMessage = driver.findElement(By.className("messageStackError")).getText();
		System.out.println("The error message is: " + errorMessage);
		
		//navigate to a new site
		driver.navigate().to("https://mail.rediff.com/cgi-bin/login.cgi"); //does not open new browser or tab
		
		//click on th sign in button
		driver.findElement(By.name("proceed")).click();
		
		Thread.sleep(3000);
		
		//pop up, change interface to alert (imported) you have to SWITCH for pop-ups
		Alert popUpAlert = driver.switchTo().alert(); //pop up is an alert
		
		Thread.sleep(3000);
		
		//capture message and print
		String message = popUpAlert.getText();
		System.out.println("The alert message is: " + message);
		
		//accepting the pop-Up
		popUpAlert.accept();
		Thread.sleep(3000);
		driver.quit();

	}

}
