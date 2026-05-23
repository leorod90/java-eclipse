package lesson12;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTable {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://money.rediff.com/indices");
		
		driver.findElement(By.id("showMoreLess")).click();
		//*[@id="dataTable"]/tbody/tr
		
		//trying to count how many rows we have in our table
		List<WebElement> row = driver.findElements(By.xpath("//*[@id=\"dataTable\"]/tbody/tr"));
		int rowCount = row.size();
		
		//rows are constant but columns are changing
		//*[@id="dataTable"]/tbody/tr[1]/td[1]/a
		//*[@id="dataTable"]/tbody/tr[2]/td[1]/a
		//*[@id="dataTable"]/tbody/tr[3]/td[1]/a
		
		//Divide the xpath into two different parts (first/last)
		String firstPart = "//*[@id=\"dataTable\"]/tbody/tr[";
		String lastPart = "]/td[1]/a";
		
		for(int i = 1; i <= rowCount; i++) {
			String fullXpath = firstPart + i + lastPart;
			WebElement indicesElement = driver.findElement(By.xpath(fullXpath));
			String indicesValue = indicesElement.getText();
			System.out.println("Indices name at " + i + " "+ indicesValue );
			
//			if(indicesElement.getText().equals("S&P BSE 500")) {
//			System.out.println("Indices name: " + indicesElement.getText() + " is found! at position " + i);
//			break;
//			}
			
		}
	}	
}

	//*[@id="dataTable"]/tbody/tr[1]
	//*[@id="dataTable"]/tbody/tr[2]
	//*[@id="dataTable"]/tbody/tr[3]

	//*[@id="dataTable"]/tbody/tr[1]/td[1]/a
	//*[@id="dataTable"]/tbody/tr[1]/td[2]/a
	//*[@id="dataTable"]/tbody/tr[1]/td[4]/a
	//*[@id="dataTable"]/tbody/tr[1]/td[5]/a
