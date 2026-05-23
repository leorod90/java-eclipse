package browserAutomation;

import org.openqa.selenium.firefox.FirefoxDriver;

public class OpenInFirefox {

	public static void main(String[] args) {

		System.setProperty("webdriver.gecko.driver", "C:\\New ProSmart Tools\\geckodriver.exe");
		FirefoxDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://accounts.google.com/");
	}

}
