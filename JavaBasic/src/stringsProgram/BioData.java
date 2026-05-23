package stringsProgram;

public class BioData {

	public static void main(String[] args) {
//*		Write a program that initializes the following variables:
//		NAME, CITY, AGE, COLLEGE, PROFESSION, ANIMAL, PET-NAME.
//		Print the following statement using the variables:
//		Once there was a person named NAME who lived in CITY. At the age of AGE, NAME went to
//		college at COLLEGE. NAME graduated and went to work as a PROFESSION. Then, NAME
//*		adopted a(n) ANIMAL named PET-NAME.
		
		String name = "Sarah";
		String city = "New York City";
		int age = 18;
		String college = "Columbia University";
		String profession = "accountant";
		String animal = "cat";
		String petName = "winter";
		
		System.out.println("Once there was a person named " + name + " who lived in " + city + ". \nAt the age of " + age + ", " + name +
						  " went to college at " + college + ".\n" + name + " graduated and went to work as an " + profession + ". \nThen "
						  + name + " adopted a " + animal + " named " + petName + ".");
		

	}

}
