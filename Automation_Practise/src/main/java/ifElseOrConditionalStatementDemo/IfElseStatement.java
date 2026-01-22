package ifElseOrConditionalStatementDemo;

/**
 * High-Level Summary: This class demonstrates Conditional Logic using if-else
 * statements. Decision making in Java depends on evaluating a boolean
 * expression (something that results in true or false).
 */
public class IfElseStatement {

	public static void main(String[] args) {

		int age = 19;

		/*
		 * EXAMPLE 1: RELATIONAL CHECK If the condition (age >= 18) is true, the first
		 * block runs. If it is false, the 'else' block runs.
		 */
		if (age >= 18) {
			System.out.println("Eligable for vote");
		} else {
			System.out.println("Not eligable for vote");
		}

		System.out.println("-------------------------------");

		/*
		 * EXAMPLE 2: MATHEMATICAL LOGIC (EVEN vs ODD) Detailed breakdown of if(age % 2
		 * == 0): * 1. The Modulus Operator (%) finds the REMAINDER of a division. 2.
		 * When you divide any number by 2, the remainder can only be 0 or 1. 3. If
		 * (Remainder is 0) -> The number is perfectly divisible by 2 (Even). 4. If
		 * (Remainder is 1) -> The number is not perfectly divisible by 2 (Odd). *
		 * Calculation for age = 19: 19 / 2 = 9 with a remainder of 1. Therefore, (19 %
		 * 2) results in 1. The condition (1 == 0) is FALSE, so it jumps to the 'else'
		 * block.
		 */
		if (age % 2 == 0) {
			System.out.println("Even number");
		} else {
			System.out.println("Odd number");
		}

		System.out.println("-------------------------------");

		/*
		 * WHY USE SWITCH? 1. Readability: It looks cleaner than 7 'if-else' statements.
		 * 2. Performance: For many cases, switch is slightly faster as it jumps
		 * directly to the matching case via a "look-up table".
		 */
		int weekNo = 0;

		switch (weekNo) {
		case 1:System.out.println("Monday");
		break; // TERMINATOR: Prevents execution of cases below it.
		case 2:System.out.println("Tuesday");
		break;
		case 3:System.out.println("Wednesday");
		break;
		case 4:	System.out.println("Thursday");
		break;
		case 5:System.out.println("Friday");
		break;
		case 6:System.out.println("Saturday");
		break;
		case 7:System.out.println("Sunday");
		break;
		default:
			/*
			 * ERROR HANDLING: The default block acts as a "catch-all". If weekNo is 10,
			 * none of the cases match, so this runs.
			 */
			System.out.println("Invalid week number: Please provide 1-7");

		}

	}

}