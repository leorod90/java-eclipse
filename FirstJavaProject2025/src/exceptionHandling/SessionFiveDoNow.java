package exceptionHandling;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class SessionFiveDoNow {

	public static void main(String[] args) {

		System.out.println("---- Do Now Assignment: Session 4 Recap ----");
		
		//Make an object out of properties file, import from java.util
		Properties prop = new Properties();
		FileInputStream fis = null; //import from java.io
		
		//The path: right click on data.properties and click on properties and copy the location path
		try {
			String filePath = "src\\main\\properties\\Data.properties"; //Create an object of the file path
			fis = new FileInputStream(filePath);
			prop.load(fis);
			
			//Read Properties file by passing your keys in the parameters from data properties
			String browser = prop.getProperty("test.browser");
			String url = prop.getProperty("test.url");
			String username = prop.getProperty("test.username");
			String password = prop.getProperty("test.password");
			
			System.out.println("Broswer: " + browser);
			System.out.println("Url: " + url);
			
			//Convert browser into uppercase:
			System.out.println("Browser in uppercase: " + browser.toUpperCase());
			
			String timeout = prop.getProperty("test.timeout"); //this does not belong to any key values we have
			System.out.println("Value from a non exisisting key test.timeout: " + timeout);
		
		} catch (FileNotFoundException e) 
		
		{
			System.out.println("Error: File not found in the specified directory");
			System.out.println("Detailed error: " + e.getMessage());
		} catch (IOException e) { //this is needed to fix the error for prop.load(fis);
			e.printStackTrace();
			
		} finally {
			if(fis != null) {
				try {
					fis.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
	}
}
