package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class InformationRetrieval {

	public static void main(String[] args) {
		
		System.out.println("--- Learning Information Retrieval from a Web Element ---");

		String filePath = "file:///C:/Users/Sharma/Downloads/selenium_demo_page.html";

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(filePath);
		
		//getText(); will get the inner text of a Web element
		//Identify the login button and save it as a web element:
		WebElement loginBtn = driver.findElement(By.id("loginButton"));
		
		String text = loginBtn.getText();
		System.out.println("The label of the button is: " + text);
		
		//Gettingg any specific attribute value out of a web element:
		String classValue = loginBtn.getAttribute("class");
			System.out.println("The class value is: " + classValue);
			
		//Capture the tagName of a web element:
		System.out.println("Tag Name is: " + loginBtn.getTagName());
	}

}
