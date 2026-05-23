package lesson12;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot {

	public static void main(String[] args) throws IOException, Exception {

		System.setProperty("webdriver.chrome.driver", "C:\\ProSmart Tools\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		/*have your url, if you have a username & password during launch of website 
		put syntax- user:pass@ in front of the url to complete it*/
		driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
		
		//type "takesSc" and press "ctrl + space" let it autopopulate and import
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE); //import "File" from java.io,captures screenshot, output is a file
		FileHandler.copy(src, new File("C:\\Users\\Sharma\\Desktop\\Screenshot\\image.jpeg")); //use filehandler class to copy the file and add \\image. whatever format at the end and change to double \\
		System.out.println("Hurrah!! Screenshot taken.");
		
		Thread.sleep(3000);
		driver.quit();
	}
}

/**TakesScreenshot is an interface, webDriver is also an interface ChromeDriver is a class. 
I use an interface called 'takes screenshot' and i type cast my webdriver.
I use the method "get screenshot as" to help me capture that screenshot as a file and then I save 
it as a variable, Afterwards i use the 'file handler' class from selenium and I use the copy method, 
in that I pass the source and destination and that is how i capture a screenshot in a desired location 
and time*/