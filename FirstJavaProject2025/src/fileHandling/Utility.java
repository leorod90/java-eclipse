package fileHandling;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Utility {
	
	public static void readPropertiesFile(String filePath) { //create a method here that is accepting a parameter
		Properties prop = new Properties(); //create an object of properties class- import from java.util
		FileInputStream fis = null; //import from java.io- kept it outside of the block so it can be visible for the finally block
		
		try {
			fis = new FileInputStream(filePath); //will give an error, must handle it, use try/catch
			prop.load(fis); //load properties class
			System.out.println("Browser: " + prop.getProperty("browserName"));
			System.out.println("URL: " + prop.getProperty("url"));
			System.out.println("Username: " + prop.getProperty("username"));
			System.out.println("Password: " + prop.getProperty("password"));
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			
			if(fis != null) { //if file input stream is not null then it will do the try/catch
				try {
					fis.close();
					System.out.println("Properties file stream is closed.");
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
		
	}
	
	
	public static void main(String[] args) {
		System.out.println("--- Learning handling properties class ---");
	
		//Your file path from config.properties:
		//C:\Users\Sharma\eclipse-workspace\FirstJavaProject2025\src\Config.properties
		//ReadPropertiesFile is from the public static void method we created above and we are calling it here.
		//Type the method name and hit ctrl+space- then paste your file path.
		readPropertiesFile("C:\\Users\\Sharma\\eclipse-workspace\\FirstJavaProject2025\\src\\Config.properties");
		
	}

}
