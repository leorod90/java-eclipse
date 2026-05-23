package objectOrientedProgramming;

public class Student {

	//Declare the attributes/ variables of a class with students:
	//Writing it here makes the code reusable. If it's written in the main method
	//you would have to write it multiple times.
	
	//--- Attributes (Instance Variables) ---
		String name;
		int age;
		String studentID;
		int studentClass;
		
	//--- Method (Behavior) --- Access modifier and return type
		public void displayStudentInfo() {
			System.out.println("---- Display student information ----");
			
			System.out.println("Name: " + name);
			System.out.println("Student's age: " + age);
			System.out.println("Student's ID: " + studentID);
			System.out.println("Student's class: " + studentClass);
		}
	
	
	public static void main(String[] args) {

		//Create an object through Student Class:
		
		Student richard = new Student();
		richard.name = "Richard";
		richard.age = 13;
		richard.studentID = "VII-7001";
		richard.studentClass = 7;
		
		richard.displayStudentInfo();
		
		System.out.println("---- Another Student ----");
		
		Student juree = new Student();
		juree.name = "Barklay Juree";
		juree.age = 14;
		juree.studentID = "VIII-8001";
		juree.studentClass = 8;
		
		juree.displayStudentInfo();
				
		
	}

}
