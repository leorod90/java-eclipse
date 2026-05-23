package test;

/**When having to pass a usernaame and password to a secure website
 * View the url that is passed down below:
 * Format included in the URL: username:password@restoftheurl.com
 */
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class BaseAuthentication {

	@Test
	public void validateAuth() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\New ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Url- http://the-internet.herokuapp.com/basic_auth
		driver.get("http://admin:admin@the-internet.herokuapp.com/basic_auth");
		Thread.sleep(2000);
		driver.close();
	}
}
