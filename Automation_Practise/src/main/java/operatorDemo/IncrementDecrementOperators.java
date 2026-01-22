package operatorDemo;

/**
 * High-Level Summary:
 * This class demonstrates Increment (++) and Decrement (--) operators.
 * These are shorthand for adding or subtracting 1 from a variable.
 * Format: 
 * Post-fix (a++): Use current value, then increment.
 * Pre-fix (++a): Increment first, then use the new value.
 */
public class IncrementDecrementOperators {

	public static void main(String[] args) {
		
		int a = 10;
		
		/*
		 * 1. POST-INCREMENT (a++)
		 * If we uncommented 'int c = a++;':
		 * - 'c' would get the current value (10).
		 * - 'a' would then become 11.
		 */
		// int c = a++; 
		
		/*
		 * 2. PRE-INCREMENT (++a)
		 * If we uncommented 'int d = ++a;':
		 * - 'a' would immediately become 12 (if 'a' was already 11).
		 * - 'd' would get the new value (12).
		 */
		// int d = ++a;
		
		/*
		 * 3. DECREMENT (--)
		 * This subtracts 1 from the variable.
		 * Here, 'a' (starting at 10) becomes 9.
		 */
		a--; 
		
		// Printing the final value after the decrement operation.
		System.out.println("Value of a after a--: " + a); // Output: 9

	}

}