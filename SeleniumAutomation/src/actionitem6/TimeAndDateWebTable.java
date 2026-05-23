package actionitem6;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TimeAndDateWebTable {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.timeanddate.com/worldclock/");
		
		driver.findElement(By.className("row")).click();
		
		List<WebElement> row = driver.findElements(By.xpath("/html/body/div[6]/section[1]/div/section/div[1]/div/table/tbody"));
		int rowCount = row.size();
		
		String firstPart = "/html/body/div[6]/section[1]/div/section/div[";
		String lastPart = "]/div/table/tbody";
		
		for(int i = 1; i <= rowCount; i++) {
			String fullXpath = firstPart + i + lastPart;
			WebElement indicesElement = driver.findElement(By.xpath(fullXpath));
			String indicesValue = indicesElement.getText();
			System.out.println("Indices name at " + i + " "+ indicesValue );

			driver.quit();
		}

	}
}
