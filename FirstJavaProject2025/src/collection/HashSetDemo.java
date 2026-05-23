package collection;

import java.util.HashSet;
import java.util.Set;

public class HashSetDemo {

	public static void main(String[] args) {
		
		System.out.println("---- Working with Set Collection ----");
		
		//Declare a HashSet: import from java.util
		Set<String> uniqueEmails = new HashSet<>();
		
		//Use the 'add' method to add elements:
		//Remember: set collection does not allow duplicate objects
		uniqueEmails.add("user1@mail.com");
		uniqueEmails.add("user2@mail.com");
		uniqueEmails.add("user3@mail.com");
		uniqueEmails.add("user1@mail.com"); //duplicate- should not print
		uniqueEmails.add("user4@mail.com");
		
		System.out.println("HashSet (order not guaranteed): " + uniqueEmails );
		System.out.println("Size: " + uniqueEmails.size()); //size is 4 b/c of duplicate
		System.out.println("contains user4@mail.com? " + uniqueEmails.contains("user4@mail.com"));
		
		//Remove user4@mail.com:
		uniqueEmails.remove("user4@mail.com");
		System.out.println("Size after removing: " + uniqueEmails.size());
		System.out.println("contains user4@mail.com? " + uniqueEmails.contains("user4@mail.com"));
		
		//Clear:
		uniqueEmails.clear();
		System.out.println(uniqueEmails);
	}

}
