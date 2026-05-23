package objectOrientedProgramming;

public class Test {

	public static void main(String[] args) {
		
		//Create an object of master student class- it will show that information with these values
		MasterStudent jay = new MasterStudent("Jay", 15, "S001");
		jay.display();
		
		MasterStudent sharna = new MasterStudent("Sharna", "S007");
		sharna.display();
		sharna.setAge(16);
		System.out.println("Sharna's new age is: " + sharna.getAge());
	}

}
