package actionItemNew;

public class LetterGrade {

	public static void main(String[] args) {
		
/** Action Item 4: Question 3 */

		LetterGrade l = new LetterGrade();
		l.alphabetGrade(56, 73, 79, 85, 91);	
	}

		public void alphabetGrade(int a, int b, int c, int d, int e) {
			
			int average = (a+b+c+d+e)/5;
			System.out.println("The average number is: " + average);
			
			if(average <= 100 && average >= 93) {
				System.out.println("Letter grade is A");
			} else if (average <= 92 && average >= 85) {
				System.out.println("Letter grade is B");
			} else if (average <= 84 && average >= 70) {
				System.out.println("Letter grade is C");
			} else if (average <= 69 && average >= 60) {
				System.out.println("Letter grade is D");
			} else {
				System.out.println("Letter grade is F");
				System.out.println();
		}
	}
}
