package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingSpecificWebElements {

	public static void main(String[] args) throws InterruptedException {

		System.out.println("--- Handling Specific Web Elements ---");
		
		String filePath = "file:///C:/Users/Sharma/Downloads/selenium_demo_page.html";

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(filePath);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement dynamicElement = driver.findElement(By.id("triggerDynamicContent"));
		
		//To scroll to a particular element: import java script executor which is an interface 
		//Therefor you cannot create an object out of it so you have to typecast it.
//		JavascriptExecutor js = (JavascriptExecutor)driver;
//		js.executeAsyncScript("arguments[0].scrollIntoView(true)", dynamicElement); //Take me down to this element
		
		//Country Dropdown bar:
		WebElement countryDropdown = driver.findElement(By.id("countryDropdown"));
	
		//Perform a click operation on the dropdown bar:
		countryDropdown.click();
		
		//Create an object of Select class called 'select': 
		//Type 'select ctrl + space' and import and then pass the element
		Select select = new Select(countryDropdown);
		
		//3 ways to select: by visible text, by value, by index:
		//Select Canada by visible text:
		select.selectByVisibleText("Canada");
		
		Thread.sleep(2000);
		
		//Select by value:
		select.selectByValue("GBR"); //United Kingdom
		Thread.sleep(2000);
		
		//Select by index:
		select.selectByIndex(0); //Index 0 is -- Select --
		Thread.sleep(2000);
		
		//Radio buttons:
		WebElement maleRadioButton = driver.findElement(By.id("genderMale"));
		System.out.println("Male button is displayed: " + maleRadioButton.isDisplayed()); //Will give you true/ false
		System.out.println("Male button is enabled: " + maleRadioButton.isEnabled()); //Will give you true/ false

			if(maleRadioButton.isDisplayed() && maleRadioButton.isEnabled()) { //If it is true, then it will be clicked on
			maleRadioButton.click();
			}
		
		Thread.sleep(2000);
		
		//Checkbox:
		WebElement rememberMeCheckBx = driver.findElement(By.id("rememberMe"));
		System.out.println("Rememeber me checkbox is selected: " + rememberMeCheckBx.isSelected());
		
			if(rememberMeCheckBx.isSelected()) { //If this is true, then it will click
			rememberMeCheckBx.click();
			}
			
		System.out.println("Remember me checkbox is selected: " + rememberMeCheckBx.isSelected());
		
		Thread.sleep(2000);
		
		driver.quit();
	}

}
