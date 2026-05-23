package lesson5;

public class CreateObject {

	public static void main(String[] args) {
		
		//creating an object called box
		Blueprint box = new Blueprint(); //use the class name then object name and let it equal new class name
		
		box.setLength(4.5); //setting the length of the box
		box.setWidth(2.5); //setting the width of the box
		
		double boxLength = box.getLength(); //get method
		double boxWidth = box.getWidth();
		
		System.out.println("Box length is " + boxLength); //4.5
		System.out.println("Box width is " + boxWidth); //2.5
		
		
		
		//creating an object called book
		Blueprint book = new Blueprint();
		
		book.setLength(8);
		book.setWidth(5);
		
		double bookLength = book.getLength();
		double bookWidth = book.getWidth();
		
		System.out.println("Book length is " + bookLength);
		System.out.println("Book width is " + bookWidth);
		
		
		
		//creating an object called paper
		Blueprint paper = new Blueprint();
		
		double paperLength = paper.getLength();
		double paperWidth = paper.getWidth();
		
		System.out.println("Paper length is : " + paperLength);
		System.out.println("Paper width is : " + paperWidth);
		
		
		
		//creating an object called keyboard
		Blueprint keyboard = new Blueprint(14, 6.5); //through the parameters we have set the value
		
		double keyboardLength = keyboard.getLength();
		double keyboardWidth = keyboard.getWidth();
		
		System.out.println("Keyboard length is " + keyboardLength);
		System.out.println("Keyboard width is " + keyboardWidth);
		

		
		//creating an object called laptop 
		Blueprint2 laptop = new Blueprint2();
		
		laptop.setLength(14);
		laptop.setWidth(8);

		double laptopLength = laptop.getLength();
		double laptopWidth = laptop.getWidth();
		double laptopArea = laptop.calculateArea();
		
		System.out.println("Laptop length is: "+ laptopLength);
		System.out.println("Laptop width is: "+ laptopWidth);
		System.out.println("Laptop area is: "+ laptopArea);

	}
}