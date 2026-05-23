package lesson6;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenBrowser {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver","C:\\ProSmart Tools\\chromedriver.exe"); //string key (nothing is capital) and string value
		WebDriver driver = new ChromeDriver(); //polymorphism- parent vs child, mouse over errors and 'import' should pop up on top
		
		//make window maximize
		driver.manage().window().maximize();
		
		//launch facebook
		driver.get("https://www.facebook.com/"); //'.get' pop up screen, choose first option and paste your url
		Thread.sleep(5000);
		String pageTitle = driver.getTitle(); //getting the title of the page
		String pageURL = driver.getCurrentUrl(); //capturing the url of the current page
		System.out.println(pageTitle); // printing the title
		System.out.println(pageURL); //printing URL
		
		//launch google
		driver.get("https://www.google.com/");
		Thread.sleep(5000);
		String pageTitle2 = driver.getTitle();
		String pageURL2 = driver.getCurrentUrl();
		System.out.println(pageTitle2); // printing the title
		System.out.println(pageURL2); //printing URL
		
		//launch chase
		driver.get("https://www.chase.com/");
		Thread.sleep(5000);
		String pageTitle3 = driver.getTitle();
		String pageURL3 = driver.getCurrentUrl();
		System.out.println(pageTitle3); // printing the title
		System.out.println(pageURL3); //printing URL
		
		//launch amazon
		driver.get("https://www.amazon.com/");
		Thread.sleep(5000);
		String pageTitle4 = driver.getTitle();
		String pageURL4 = driver.getCurrentUrl();
		System.out.println(pageTitle4); // printing the title
		System.out.println(pageURL4); //printing URL
		
		//pauses execution (5 seconds)
		//Thread.sleep(5000); //(long millis), hover over error and click 'throws declaration' and that will appear where the method is above
	
		//closing the browser
		//driver.close(); //will close the one tab (facebook) if multiple tabs are open
		driver.quit(); //will quit the entire session (all tabs, opened through chrome driver)
		
	}

}
