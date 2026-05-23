package handlingWebElements;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestDropDownList {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C:\\New ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.wikipedia.org/");
		
		List<WebElement> values = driver.findElements(By.tagName("option")); //plural elementS
		int totalItems = values.size();
		System.out.println("Total items under this dropdown are: " + totalItems); //71
		
		System.out.println(values.get(21).getText());
		
		for (int i=0; i < totalItems; i++ ) {
		System.out.println(values.get(i).getText());
		}	
	
	}

}
