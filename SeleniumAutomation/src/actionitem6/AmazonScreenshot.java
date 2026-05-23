package actionitem6;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class AmazonScreenshot {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.amazon.com/");
		
		//type "takesSc" and press "ctrl + space" let it autopopulate and import
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE); //import "File" from java.io,captures screenshot, output is a file
		FileHandler.copy(src, new File("C:\\Users\\Sharma\\Desktop\\Screenshot\\image.jpeg")); //use filehandler class to copy the file and add \\image. whatever format at the end and change to double \\
		System.out.println("Hurrah!! Screenshot taken.");
		
		Thread.sleep(7000);
		driver.quit();
	}
}
