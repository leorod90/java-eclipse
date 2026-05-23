package objectOrientedProgramming;

public class Director extends Manager {
	String name = "Director";
	
	@Override
	public void work() {
		System.out.println("The " + name + " is directing.");
	}

	public void directReport() {
		super.work();
		super.showEmployeeWork();
	}
}
