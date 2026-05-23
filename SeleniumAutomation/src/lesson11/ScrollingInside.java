package lesson11;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingInside {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://accounts.google.com/signup/v2/webcreateaccount?continue=https%3A%2F%2Fmyaccount.google.com%3Futm_source%3Daccount-marketing-page%26utm_medium%3Dcreate-account-button&flowName=GlifWebSignIn&flowEntry=SignUp");
		driver.findElement(By.xpath("//*[@id=\"lang-chooser\"]/div[1]/div[1]/div[10]/span")).click();
	
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		//the cssSelector for the entire table .document.querySelector('.OA0qNb.ncFHed').scrollBy(0,500)
		Thread.sleep(5000);
		js.executeScript("document.querySelector('.OA0qNb.ncFHed').scrollBy(0,800)");
		Thread.sleep(5000);
	
		driver.quit();
	}

}
