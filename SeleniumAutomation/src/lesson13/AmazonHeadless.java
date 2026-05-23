package lesson13;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class AmazonHeadless {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
		ChromeOptions options = new ChromeOptions();
		options.setHeadless(true);
		WebDriver driver = new ChromeDriver(options);
		
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.amazon.com/");
		
		//Capturing the title from launching the URL
		String title = driver.getTitle();
		System.out.println("Title is: " + title);
		String expectedTitle = "Amazon.com. Spend less. Smile more.";
		
		//condition
		if(title.equals(expectedTitle)) {
			System.out.println("Test passed");
		}else {
			System.out.println("Test failed. Title did not match");
		}
		driver.quit();
	}

}
