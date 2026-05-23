package introductionJava;

public class ObjectDemo {

	public static void main(String[] args) {

	// Declaring Object (class)
		
		// Ex: Name, age, interest rate, city, Date of birth
		Object obj[] = new Object[5]; //contains 5 data types, 'obj' is your variable
		
		obj[0] = "Mackgaiver";
		obj[1] = 35;
		obj[2] = 4.32;
		obj[3] = "Paris";
		obj[4] = "1/1/1985";
		System.out.println(obj[2]); //4.32
		
		for (int i = 0; i < obj.length; i++) {
			System.out.println(obj[i]); //will print everything
		}
	}

}
