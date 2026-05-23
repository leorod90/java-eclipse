package lesson10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathAxes {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://money.rediff.com/gainers/bse/daily/groupa");
		
		// //*[@id=\"leftcontainer\"]/table/tbody/tr[13]/td[1]/a/self::a copied from website xpath
		//'self' returning the current node
		System.out.println(driver.findElement(By.xpath("//*[@id=\"leftcontainer\"]/table/tbody/tr[13]/td[1]/a/self::a")).getText()); //copy xpath from the website ater inspecting MOIL and add the 'self' axes after it- done in 1 step

		//use of 'parent'
		WebElement parent = driver.findElement(By.xpath("//*[@id=\"leftcontainer\"]/table/tbody/tr[13]/td[1]/a/parent::td"));
		System.out.println(parent.getText()); //MOIL, same instructions as above, done in steps we learned previously with web element (2 steps)
	
		// //*[@id="leftcontainer"]/table/tbody/tr[13]/td[1]/a/ancestor::tr/child::td
		//ancestor --> child
		WebElement ancestorChild = driver.findElement(By.xpath("//*[@id=\"leftcontainer\"]/table/tbody/tr[13]/td[1]/a/ancestor::tr/child::td"));
		System.out.println(ancestorChild.getText()); //goes from your ancestor 'tr' to its child which is 'td' and it has only one element, MOIL
	}

}
