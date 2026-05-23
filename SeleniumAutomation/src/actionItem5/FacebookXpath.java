package actionItem5;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookXpath {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		
//		//div[@id="reg_form_box"]/child::div[10]/button //sign up button
//		//input[@id='u_4_g_Ce']/following::input[2]		// password
		
	}

}
