package lesson13;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WorldClock {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.timeanddate.com/worldclock/?continent=namerica");
		
		//step 1: get the number of rows
		List<WebElement> rows = driver.findElements(By.xpath("//tbody/tr"));
		int rowNumber = rows.size();
		System.out.println("The row size is: " + rowNumber);
		
		//step 2: capture the columns
		List<WebElement> columns = driver.findElements(By.xpath("//tbody/tr[1]/td"));
		int columnNumber = columns.size();
		System.out.println("The column size is: " + columnNumber);

		
		//step 3: Iterate through rows and columns to capture the value of every cell 
		//for loop makes sure you dont have to do it repeatedly over 100 times
		for(int i = 1; i <= rowNumber; i++) { 
			for(int j = 1; j <= columnNumber; j++) {
			System.out.print(driver.findElement(By.xpath("//tbody/tr[" +i+ "]/td[" +j+ "]")).getText() + ", "); //gives you the text of the first row and first column so change [1] [1] to [i] [j] to get all rows and columns
			}
			System.out.println();
			System.out.println("-----------------------------------");
		}
		
		driver.quit();
		System.out.println("All the values are captured.");
	}

}
