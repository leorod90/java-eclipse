package handlingWebElements;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class TestHeadless {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C:\\New ProSmart Tools\\chromedriver.exe");
		
		//Added lines of code- browser will not get populated
		ChromeOptions options = new ChromeOptions();
		options.setHeadless(true);
		WebDriver driver = new ChromeDriver(options);
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15));
		driver.get("https://www.amazon.com/");
		
		System.out.println(driver.getTitle());
	}

}
