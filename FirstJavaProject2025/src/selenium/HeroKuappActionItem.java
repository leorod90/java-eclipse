package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HeroKuappActionItem {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver(); //Launch Chrome
		driver.manage().window().maximize(); //Maximize screen
		driver.get("https://formy-project.herokuapp.com/form"); //Launch website
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		//Verify first name, last name and job title fields are displayed:
		WebElement firstName = driver.findElement(By.id("first-name"));
		firstName.clear();
		System.out.println("The first name field is displayed: " + firstName.isDisplayed());
		
		WebElement lastName = driver.findElement(By.id("last-name"));
		lastName.clear();
		System.out.println("The last name field is displayed: " + lastName.isDisplayed());
		
		WebElement jobTitle = driver.findElement(By.id("job-title"));
		jobTitle.clear();
		System.out.println("The job title field is displayed: " + jobTitle.isDisplayed());
		
		//Send keys to each field:
			if(firstName.isDisplayed() && lastName.isDisplayed() && jobTitle.isDisplayed()) {
			firstName.sendKeys("Sharma");
			lastName.sendKeys("Ema");
			jobTitle.sendKeys("QA Engineer");
			}
		
		Thread.sleep(2000);
		
		//Verify education radio buttons:
		WebElement radioBtn1 =	driver.findElement(By.id("radio-button-1"));
		System.out.println("Radio button for 'High School' is displayed: " + radioBtn1.isDisplayed());
		
		WebElement radioBtn2 = driver.findElement(By.id("radio-button-2"));
		System.out.println("Radio button for 'College' is displayed: " + radioBtn2.isDisplayed() );
			if(radioBtn2.isDisplayed()) {
			radioBtn2.click();
			}
			System.out.println("Radio button for 'College' is selected.");
		
		WebElement radioBtn3 = driver.findElement(By.id("radio-button-3"));
		System.out.println("Radio button for 'Grad School' is displayed: " + radioBtn3.isDisplayed());
		Thread.sleep(2000);
		
		//Verify gender checkboxes:
		WebElement maleCheckbox = driver.findElement(By.id("checkbox-1"));
		System.out.println("Male checkbox is displayed: " + maleCheckbox.isDisplayed());
		
		WebElement femaleCheckbox = driver.findElement(By.id("checkbox-2"));
		System.out.println("Female checkbox is displayed: " + femaleCheckbox.isDisplayed());
			if(femaleCheckbox.isDisplayed()) {
			femaleCheckbox.click();
			}
			System.out.println("Female checkbox is selected.");
		
		WebElement preferNotCheckbox = driver.findElement(By.id("checkbox-3"));
		System.out.println("Prefer not to say checkbox is displayed: " + preferNotCheckbox.isDisplayed());
		Thread.sleep(2000);
		
		//Years of experience field:
		WebElement experienceDropdown =	driver.findElement(By.id("select-menu"));
		Select select = new Select(experienceDropdown);
		select.selectByValue("2"); 
		System.out.println("Selected 2-4 years of experience.");
		Thread.sleep(2000);
		
		//Date Calender field:
		WebElement date = driver.findElement(By.id("datepicker"));
		date.clear();
		date.sendKeys("07/10/2025");
		System.out.println("The date has been selected.");
		Thread.sleep(2000);
		
		//Click Submit:
		driver.findElement(By.xpath("//a[text()='Submit']")).click();
		
		//Confirmation
		WebElement confirm = driver.findElement(By.className("alert"));
			if(confirm.isDisplayed() && confirm.getText().contains("The form was successfully submitted!")) {
				System.out.println("The form has been successfully submitted!");
			} else {
				System.out.println("The form submission has failed.");
			}
		Thread.sleep(2000);
		
		//Close browser:
		driver.quit();
	}

}
