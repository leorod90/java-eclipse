package lesson5;

public class Blueprint {
	
	private double length; //length is a variable
	private double width; // private means use setter/ getter method
	
	public Blueprint () { //creating a constructor, () = method
		length = 12;
		width = 8.5;
	}
	
	public Blueprint(double len, double wid) { //using these parameters to accept the constructor above
		length = len;
		width = wid;
		
	}
	//setter method to set length and width
	public void setLength(double l) {
		length = l;
	}
	
	public void setWidth(double w) {
		width = w;
	}
	
	//getting the length (getter method)
	public double getLength () {
		return length;
	}
	
	public double getWidth() {
		return width; 
	}
}
	
