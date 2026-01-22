package operatorDemo;

/**
 * High-Level Summary:
 * This class demonstrates Logical Operators in Java.
 * Logical operators work with boolean values (true/false) and are 
 * essential for control flow (if-statements and loops).
 */
public class LogicalOperators {

	public static void main(String[] args) {
		
		// Initializing boolean variables
		boolean a = true;
		boolean b = false;
		
		/*
		 * 1. Logical AND (&&)
		 * Returns true ONLY if BOTH variables are true.
		 * Since b is false, the result is false.
		 * (Known as 'Short-circuit' operator)
		 */
		System.out.println("a AND b: " + (a && b)); // Output: false
		
		/*
		 * 2. Logical OR (||)
		 * Returns true if AT LEAST ONE variable is true.
		 * Since a is true, the result is true.
		 */
		System.out.println("a OR b: " + (a || b));  // Output: true
		
		/*
		 * 3. Logical NOT (!)
		 * This is a unary operator that reverses/flips the boolean value.
		 * If it was true, it becomes false.
		 */
		System.out.println("NOT a: " + (!a));       // Output: false
		
		/*
		 * 4. Logical NOT (!) applied to b
		 * Since b was false, it becomes true.
		 */
		System.out.println("NOT b: " + (!b));       // Output: true

	}

}