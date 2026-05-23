package browserAutomation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class OpenBrowser {
	public static String browser = "firefox"; //replace this with any browser to run on that browser
	public static WebDriver driver; //declare a global variable and import

	public static void main(String[] args) {
		
		if(browser.equals("chrome")) {
		System.setProperty("webdriver.chrome.driver", "C:\\New ProSmart Tools\\chromedriver.exe");
		driver = new ChromeDriver();

	}else if(browser.equals("firefox")) {
		System.setProperty("webdriver.gecko.driver", "C:\\New ProSmart Tools\\geckodriver.exe");
		driver = new FirefoxDriver();
		
	}else if(browser.equals("edge")) {
		System.setProperty("webdriver.edge.driver", "C:\\New ProSmart Tools\\msedgedriver.exe");
		driver = new EdgeDriver();
	}else {
		System.out.println("Please set a correct browser.");
	}
		driver.manage().window().maximize();
		driver.get("https://accounts.google.com/");

		
	}

}
