package introductionJava;

public class SwitchCaseDemo {

	public static void main(String[] args) {
// Syntax of switch case
	/* switch (expression/ variable) {
	 * 	case value1:
	 * 		code to be executed;
	 * 		break;
	 * 	case value2:
	 * 		code to be executed;
	 * 		break;
	 * 	case value3:
	 * 		code to be executed;
	 * 		break;
	 * 	default:
	 * 		code to be executed;
	 * }
	 */

		String fruit = "mango";
		switch (fruit) {
		case "mango":
			System.out.println("This is a popular fruit in South Asia");
			break;
		case "Jack fruit":
			System.out.println("This is the national fruit of Bangladesh");
			break;
		case "Avocado":
			System.out.println("This is widely available in South America");
			break;
		case "Dragon fruit":
			System.out.println("This is a popular fruit in East Asia");
			break;
		default:
			System.out.println("This fruit is not known to me!!");
			
		}
	}

}
