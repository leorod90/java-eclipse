package actionitem6;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class FacebookSignUp {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://facebook.com");
		
		//Clicking on Create An Account
		driver.findElement(By.cssSelector("._42ft._4jy0._6lti._4jy6._4jy2.selected._51sy")).click();
		
		//First and Last Name
		WebElement firstName = driver.findElement(By.name("firstname"));
		firstName.sendKeys("Sharma");
		WebElement lastName = driver.findElement(By.name("lastname"));
		lastName.sendKeys("Ema");
		
		//Email and password
		WebElement emailNumber = driver.findElement(By.name("reg_email__"));
		emailNumber.sendKeys("sharmaema@testmail.com");
		WebElement emailConfirm = driver.findElement(By.name("reg_email_confirmation__"));
		emailConfirm.sendKeys("sharmaema@testmail.com");
		WebElement password = driver.findElement(By.id("password_step_input"));
		password.sendKeys("testpassword");
		
		//Birthday month
		WebElement birthdayMonth = driver.findElement(By.name("birthday_month"));
		Select dropDown = new Select(birthdayMonth);
		dropDown.selectByVisibleText("Dec");

		//Birthday day
		WebElement birthDate = driver.findElement(By.name("birthday_day"));
		Select dateDropDown = new Select(birthDate);
		dateDropDown.selectByVisibleText("12");
		
		//Birthday year
		WebElement birthYear = driver.findElement(By.name("birthday_year"));
		Select yearDropDown = new Select(birthYear);
		yearDropDown.selectByVisibleText("1993");

		//Selecting Gender
		WebElement gender = driver.findElement(By.className("_58mt"));
		gender.click();
		
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE); 
		FileHandler.copy(src, new File("C:\\Users\\Sharma\\Desktop\\Screenshot\\image.jpeg"));
		
		Thread.sleep(5000);
		driver.quit();
		
	}

}
