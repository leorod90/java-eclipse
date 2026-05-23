package handlingWebElements;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class TestDropDown {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C:\\New ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15));
		driver.get("https://gcreddy.com/project/create_account.php");
		
		//Handling drop down with select class:
		Select dropDown = new Select(driver.findElement(By.name("country")));
		dropDown.selectByVisibleText("Bahamas");
		
		List allOptions = dropDown.getOptions(); //import LIST class from java.util
		System.out.println("Available options are: " + allOptions.size());
		
	}

}
