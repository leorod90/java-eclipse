package handlingWebElements;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestWebTable {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C:\\New ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15));
		driver.get("https://www.timeanddate.com/worldclock/?continent=namerica");
		
/**Xpath of the table: //table[@class='zebra fw tb-theme']
>> Rows: //table[@class='zebra fw tb-theme']/tbody/tr */
		
		//Step 1: List of all the rows-
		List<WebElement> rows = driver.findElements(By.xpath("//table[@class='zebra fw tb-theme']/tbody/tr"));
		int totalRows = rows.size(); //data type is an integer
		System.out.println("Number of rows in this table is: " + totalRows);
		
/** >> Columns: //table[@class='zebra fw tb-theme']/tbody/tr[1]/td[1] */
		
		//Step 2: List all the columns-
		List<WebElement> columns = driver.findElements(By.xpath("//table[@class='zebra fw tb-theme']/tbody/tr[1]/td"));
		int totalColumns = columns.size();
		System.out.println("Number of columns in this table is: " + totalColumns);
		
		//Step 3: use nested FOR LOOP for all the values in the table-
		for (int i=1; i<=totalRows; i++) {
			for (int j=1; j<=totalColumns; j++) {
		String value = driver.findElement //string data type since we're trying to get text
		(By.xpath("//table[@class='zebra fw tb-theme']/tbody/tr["+i+"]/td["+j+"]")).getText();
		System.out.println(value + " ");
			}
				System.out.println();
				System.out.println("============================");
			}
		driver.quit();
		System.out.println("North America time is captured.");
		
	}

}
