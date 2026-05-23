package handlingWebElements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestingEditField {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver", "C:\\New ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("http://gcreddy.com/project/admin/login.php");
		
		WebElement userName = driver.findElement(By.name("username"));
		
	//Validation:
		boolean status = userName.isDisplayed();
		System.out.println("The field is displayed: " + status);
		
		boolean condition = userName.isEnabled();
		System.out.println("The field is enabled: " + condition);
		
		String typeOfInput = userName.getAttribute("type");
		System.out.println("The type of the field is: " + typeOfInput);
		
		userName.sendKeys("IamEnabled");
		
		Thread.sleep(3000);
		driver.quit();
	}

}
