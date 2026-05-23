package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
WebDriver driver; 
	
	public HomePage(WebDriver driver) { 
		this.driver = driver; //Constructor
		PageFactory.initElements(driver, this); //this refers to homepage.class	
	}
	
	//With the help of these locators we are finding the specific fields
	@FindBy(id= "user-name") 
	WebElement usernameField;
	
	@FindBy(id= "password")
	WebElement passwordField;
	
	@FindBy(xpath= "//input[@id='login-button']")
	WebElement loginButton;
	
	//Create a method that would perform actions
	public void login(String user, String pass) {
		usernameField.sendKeys(user);
		passwordField.sendKeys(pass);
		loginButton.click(); //Does not need parameters since you're not typing anything, simply clicking which the method itself can do.
	}	

}
