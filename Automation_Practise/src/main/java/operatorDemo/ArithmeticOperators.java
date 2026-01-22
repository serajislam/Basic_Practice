package operatorDemo;

/**
 * High-Level Summary:
 * This class demonstrates Arithmetic Operators in Java.
 * These operators are used to perform mathematical calculations on numeric types
 * like byte, short, int, long, float, and double.
 */
public class ArithmeticOperators {

	public static void main(String[] args) {
		
		// Initializing integer variables
		int a = 50;
		int b = 10;
		
		/* * 1. Addition (+)
		 * Returns the sum of two numbers.
		 */
		System.out.println("Sum: " + (a + b)); // Output: 60
		
		/* * 2. Subtraction (-)
		 * Returns the difference.
		 */
		System.out.println("Difference: " + (a - b)); // Output: 40
		
		/* * 3. Multiplication (*)
		 * Returns the product.
		 */
		System.out.println("Product: " + (a * b)); // Output: 500
		
		/* * 4. Division (/)
		 * Returns the quotient. 
		 * IMPORTANT: In integer division, Java discards the decimal (remainder).
		 */
		System.out.println("Quotient: " + (a / b)); // Output: 5
		
		/* * 5. Modulus (%)
		 * Returns the remainder of the division.
		 * Example: 50 / 10 goes 5 times exactly, so remainder is 0.
		 */
		System.out.println("Remainder: " + (a % b)); // Output: 0

	}

}