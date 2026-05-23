package lesson7;

public class LetterGrade {

	public static void main(String[] args) {
		
		int [] scores = {99, 97, 95, 96, 94, 98, 99}; //captured 7 test scores in the array
		int total = 0;
		double avg; // variable for average

		for (int i = 0; i < 7; i++) {
			System.out.println("Score is " + scores[i]); //the above scores in the array will print. Remember array length starts with 0
			total = total + scores[i]; //setting the variable for total
		}
		
		avg = total/7;
			System.out.println("The average score is: " + avg);
			
		if (avg >= 90 && avg <= 100) { //'logical and' operator to give a range of 90-100
			System.out.println("Letter grade: A");
		} else if(avg >= 80 && avg <= 89) { 
			System.out.println("Letter grade: B");
		} else if(avg >= 70 && avg <= 79) { 
			System.out.println("Letter grade: C");
		} else if(avg >= 60 && avg <= 69) { 
			System.out.println("Letter grade: D");
		} else {
			System.out.println("Letter grade: F"); //anything else under 60 will be an 'F'
		}
	}
}
