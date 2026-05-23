package lesson13;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FacebookAutomation {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://www.facebook.com");
		
		//clicking on create an account
		WebElement createAccount = driver.findElement(By.linkText("Create new account"));
		createAccount.click();
		
		//locators to fill in all fields on sign up panel
		WebElement firstName = driver.findElement(By.name("firstname"));
		WebElement lastName = driver.findElement(By.name("lastname"));
		WebElement email = driver.findElement(By.name("reg_email__"));
		WebElement newPassword = driver.findElement(By.name("reg_passwd__"));
		WebElement month = driver.findElement(By.id("month"));
		WebElement day = driver.findElement(By.id("day"));
		WebElement year = driver.findElement(By.id("year"));
		
		//drop down menu bar
		Select dropMonth = new Select(month);
		Select dropDay = new Select(day);
		Select dropYear = new Select(year);
		
		//sending keys for each field
		firstName.sendKeys("ABC");
		lastName.sendKeys("XYZ");
		email.sendKeys("abc@testmail.com");
		newPassword.sendKeys("testing");
		
		//choosing values from drop down bars
		dropMonth.selectByVisibleText("Jan");
		dropDay.selectByIndex(5); //integer value does not need quotations
		dropYear.selectByVisibleText("1937");
		
		/**selecting a gender- xpath = anything with text that is not link text uses the tag "contains" 
		* in [] put text(), and in single quotations the 'specific text' and close it off */
		WebElement gender = driver.findElement(By.xpath("//label[contains(text(), 'Male')]"));
		gender.click();
		
		Thread.sleep(3000);
		driver.quit();
	}

}
