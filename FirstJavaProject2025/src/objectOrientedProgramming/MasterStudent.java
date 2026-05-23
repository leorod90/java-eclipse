package objectOrientedProgramming;

public class MasterStudent {
//Instance variable or class variable -- this does not have a main method
	private String name;
	private int age;
	private String studentID;
	
	//Using GETTER method when above goes private
	public String getName() {
		return this.name;
	}
	public int getAge() {
		return this.age;
	}
	public String getStudentID() {
		return this.studentID;
	}
	
	
	//Using SETTER method:
	public void setAge(int newAge) {
		if (newAge > 0 && newAge < 125) {
			this.age = newAge;
		}
	}
	
	
	
	
	public MasterStudent(String name, int age, String studentID) {
		
		this.name = name;
		this.age = age;
		this.studentID = studentID;
	}
	
	//Method Overloading: change your parameters from 3 to 2 so it wont give an error
	public MasterStudent(String name, String studentID) {
		
		this.name = name;
		this.age = 15;
		this.studentID = studentID;
	}
	
	public void display() {
		System.out.println(name + " is " + age + ". " + name + "'s student ID is: " + studentID);
	}
}
