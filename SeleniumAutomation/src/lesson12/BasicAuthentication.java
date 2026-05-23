package lesson12;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicAuthentication {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		/*have your url, if you have a username & password during launch of website 
		put syntax- user:pass@ in front of the url to complete it*/
		driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
		
		
		
	}

}
