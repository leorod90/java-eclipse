package objectOrientedProgramming;

public class Manager extends Employee {

	String name = "Manager";
	
	@Override
	public void work() {
		System.out.println("The " + name + " is managing.");
	}
	
	public void showEmployeeWork() {
		super.work();
	}
}
