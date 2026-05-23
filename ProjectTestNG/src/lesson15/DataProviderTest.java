package lesson15;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderTest {

	@Test(dataProvider = "dataSet") //this is needed to run the method below and pass the name of the method
	public void providerTest(String name, String pass) {
		System.out.println(name + " == " + pass);
	}
	
	@DataProvider
	public String[][] dataSet() { //method name
		String[][] dataset = new String[4][2]; //variable name, make sure different from method [rows][columns]
		dataset[0][0] = "name1"; //remember arrays start with 0
		dataset[0][1] = "pass1";
		
		dataset[1][0] = "name2";
		dataset[1][1] = "pass2";
		
		dataset[2][0] = "name3";
		dataset[2][1] = "pass3";
		
		dataset[3][0] = "name4";
		dataset[3][1] = "pass4";

		return dataset;
	}
}
