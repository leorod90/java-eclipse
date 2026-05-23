package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstSelenium {

	public static void main(String[] args) throws InterruptedException {

		//Open/ Launch Browser: import selenium ref libray, type WebDriver and hit ctrl + space
		WebDriver driver = new ChromeDriver(); //create an oject of chrome driver and import
		
		//Make it full screen/ maximize: You need to call some methods
		driver.manage().window().maximize();
		
		//Open URL:
		driver.get("https://www.google.com/");
		
		//Get the title of the page:
		String pageTitle = driver.getTitle(); //will return you a string so save it as a string variable
		System.out.println("Title of the google page is: " + pageTitle);	
		
		//Open another URL:
		//Create a delay before opening up the next URL
		Thread.sleep(2000); //delay is 2 seconds-- add throws declaration for error
		driver.get("https://www.selenium.dev/");
		pageTitle = driver.getTitle();
		System.out.println("Title of the selenium page is: " + pageTitle);
		
		Thread.sleep(2000);
		
		//Open another URL:
		driver.get("https://www.target.com/");
		pageTitle = driver.getTitle();
		System.out.println("Tile of the target page is: " + pageTitle);
		
		Thread.sleep(2000);
		
		driver.navigate().to("https://automationexercise.com/");
		
		Thread.sleep(2000);
		
		//Takes you back one:
		driver.navigate().back(); //Takes you back to target
		Thread.sleep(2000);
		
		driver.navigate().back(); //Takes you back to selenium
		Thread.sleep(2000);
		
		//Takes you forward:
		driver.navigate().forward(); //From selenium should take you forward to target again
		Thread.sleep(2000);
		
		//Refresh the page:
		driver.navigate().refresh();
		System.out.println("Current page after refresh: " + driver.getTitle());

		//Closing the browser: close is less powerful than quit.
		//Close will only close one tab
		//Quit will close all the open tabs
//		driver.close();
		driver.quit();
	}

}
