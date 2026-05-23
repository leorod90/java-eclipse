package collection;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {

	public static void main(String[] args) {

		System.out.println("--- Learning HashMap ---");
		
		//Type Map and import from java.util
		Map<String, String> configMap = new HashMap<>();
		
		//HasMap will use the 'put' method: parameters are String key, value
		configMap.put("Browser", "Chrome");
		configMap.put("URL", "https://www.google.com");
		configMap.put("Username", "testuser");
		configMap.put("Password", "test123");
		configMap.put("Browser", "Firefox"); //Key browser already exists, previous value Chrome will be replaced.

		System.out.println("HashMap (order not maintained): " + configMap);
	}

}
