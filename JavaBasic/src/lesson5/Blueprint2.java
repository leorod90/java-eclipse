package lesson5;

public class Blueprint2 extends Blueprint { //will inherit from the parent class "Blueprint"
	
	double area; 
	
	
	public double calculateArea() { //method/ function
		
		area = super.getLength() * super.getWidth(); //creating a functionality getting the length & width from parent class
		return area;
		
	}

}
