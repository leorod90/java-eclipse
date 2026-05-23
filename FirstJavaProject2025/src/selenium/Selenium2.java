package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium2 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver(); //import
		
		//Maximize and Navigate to the website:
		driver.manage().window().maximize();
		driver.navigate().to("https://automationexercise.com/");
		
		Thread.sleep(2000); //add throws declaration
		
		//Expected title:
		String expectedTitle = "Automation Exercise";
		
		//Actual title of the page:
		String actualTitle = driver.getTitle();
		System.out.println("The title of the page is: " + actualTitle);
		
		//Compare titles- for two strings do NOT use == operator. Use equals method instead.
		if(expectedTitle.equals(actualTitle)) {
			System.out.println("Test passed: Title matches!");	
		} else {
			System.out.println("Test Failed");

		}
			
	}

}
