package selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingAlerts {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		System.out.println("Launched url: " + driver.getCurrentUrl());
		Thread.sleep(1000);
		
		//(1) Use Xpath to locate the first alert:
		driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
		System.out.println("--- Clicking  on the first alert ---");
		Thread.sleep(1000);
		
		//Will change the focus to the alert:
		Alert alert = driver.switchTo().alert(); //import Alert, 'alert' is an object of Alert class
		System.out.println("Alert text: " + alert.getText());
		
		//Use the 'alert' variable with a method since you cannot inspect the alert pop up
		alert.accept(); //in the background it will click on the 'ok' button
		System.out.println("Alert accepted.");
		
		//(2) JS Confirm Alert:
		System.out.println("--- Clicking on JS Confirm button ---");
		driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
		Thread.sleep(1000);
		//switchTo() tells Selenium to change focus .alert(); specifies to the alert pop up.
		Alert confirmAlert = driver.switchTo().alert();
		System.out.println("Confirm Alert text: " + confirmAlert.getText()); //Prints you the alert text with getText() method
		confirmAlert.dismiss(); //clicks on cancel button
		System.out.println("Confirm alert is dismissed.");
		System.out.println("Result after canceling: " + driver.findElement(By.xpath("//p[@id='result']")).getText());
		Thread.sleep(1000);
		
		//(3) JS Prompt: Remember this alert asks for an input
		System.out.println("--- Clicking on JS Prompt ---");
		driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
		Thread.sleep(1000);
		Alert promptAlert = driver.switchTo().alert();
		System.out.println("Prompt alert text: " + promptAlert.getText());
		String promptText = "Selnium Automation - Alert Lessons";
		promptAlert.sendKeys(promptText); //Types text into the prompt
		promptAlert.accept();
		System.out.println("Prompt alert accepted with the text: " + promptText);
		System.out.println("Result after prompt: " + driver.findElement(By.xpath("//p[@id='result']")).getText());
		Thread.sleep(1000);
		
		driver.quit();
	}

}
