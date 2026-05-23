package com.store.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class ConfigDataProvider {
	Properties pro; 

	public ConfigDataProvider() { // constructor
		File src = new File(System.getProperty("user.dir") + "/Configuration/Config.properties"); // file path
		try {
			FileInputStream fis = new FileInputStream(src);
			pro = new Properties();
			pro.load(fis);
		} catch (Exception e) {
			System.out.println("Unable to read config file " + e.getMessage());
	}
}

	//will return the browser from Config.properties
	public String getBrowser() {
		return pro.getProperty("Browser"); 
	}
	
	//Returns the url from Config.properties file
	public String getUrl() {
		return pro.getProperty("Url");
	}
}
