package introductionJava;

public class TwoD_Array {

	public static void main(String[] args) {

		int [][] numberArray = new int [2][3];
		
		numberArray [0][0] = 5;
		numberArray [0][1] = 7;
		numberArray [0][2] = 9;
		numberArray [1][0] = 11;
		numberArray [1][1] = 13;
		numberArray [1][2] = 17;
		
		System.out.println(numberArray[0][0]); //will print '5'-- [0][0]
//Get the length of the OUTER LOOP: use the method of yourvariable.length
		System.out.println(numberArray.length); //will give you-- '2'
//Get the length of the INNER LOOP:	technique: freeze it at [any value]
		System.out.println(numberArray[0].length); //'3' 
	
		for (int i = 0; i < numberArray.length; i++) {
			for (int j = 0; j < numberArray[0].length; j++) {
				System.out.print(numberArray[i][j] + " ");
			}
			System.out.println();
		}
	}

}
