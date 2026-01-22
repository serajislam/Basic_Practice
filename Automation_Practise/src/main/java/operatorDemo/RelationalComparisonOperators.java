package operatorDemo;

/**
 * High-Level Summary:
 * This class demonstrates Relational Operators in Java.
 * Relational operators compare two operands and determine the relationship 
 * between them. The result is always a boolean (true or false).
 */
public class RelationalComparisonOperators {

	public static void main(String[] args) {
		
		// Initializing integer variables for comparison
		int a = 50;
		int b = 10;
		
		/*
		 * 1. Greater Than (>)
		 * Checks if the left value is strictly larger than the right value.
		 */
		System.out.println("Is a > b? " + (a > b));   // Output: true
		
		/*
		 * 2. Greater Than or Equal To (>=)
		 * Checks if the left value is larger than or exactly equal to the right.
		 */
		System.out.println("Is a >= b? " + (a >= b)); // Output: true
		
		/*
		 * 3. Less Than (<)
		 * Checks if the left value is strictly smaller than the right value.
		 */
		System.out.println("Is a < b? " + (a < b));   // Output: false
		
		/*
		 * 4. Less Than or Equal To (<=)
		 * Checks if the left value is smaller than or exactly equal to the right.
		 */
		System.out.println("Is a <= b? " + (a <= b)); // Output: false
		
		/*
		 * 5. Equal To (==)
		 * Checks if both values are exactly the same.
		 * Note: Use double equals '==' for comparison, single '=' is for assignment.
		 */
		System.out.println("Is a == b? " + (a == b)); // Output: false
		
		/*
		 * 6. Not Equal To (!=)
		 * Checks if the values are different.
		 */
		System.out.println("Is a != b? " + (a != b)); // Output: true

	}

}