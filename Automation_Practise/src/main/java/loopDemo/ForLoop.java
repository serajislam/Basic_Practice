package loopDemo;

/* * CONCEPT SUMMARY:
 * 1. FOR LOOP STRUCTURE: for(initialization; condition; update)
 * - Initialization: Sets the starting point (e.g., int i = 1).
 * - Condition: The loop runs as long as this is true (e.g., i <= 10).
 * - Update: Changes the variable after each loop (e.g., i++ or i+=1).
 * * 2. MODULO OPERATOR (%): Returns the remainder of a division.
 * - (number % 2 == 0): The number is EVEN (no remainder when divided by 2).
 * - (number % 2 != 0): The number is ODD (there is a remainder of 1).
 * * 3. INCREMENT TYPES:
 * - a++ or c+=1: Increases the value by 1.
 * - b+=2: Increases the value by 2 (skipping numbers).
 */

public class ForLoop {

	public static void main(String[] args) {
		
		// --- BASIC LOOP ---
		// Start at 1; Run while a is 5 or less; Add 1 each time
		for(int a=1; a<=5; a++) {
			System.out.println(a); // Output: 1, 2, 3, 4, 5
		}

		System.out.println("-------------------");
		
		// --- EVEN NUMBER LOOP ---
		// Start at 2; Run while b is 10 or less; Add 2 each time
		for(int b=2; b<=10; b+=2) {
			// IF b divided by 2 leaves a remainder of exactly 0...
			if(b % 2 == 0) {
				System.out.println("Even number: " + b);
			}
		}
		
		System.out.println("-------------------");
		
		// --- ODD NUMBER LOOP ---
		// int c=1: Initialize 'c' at 1
		// c<=10: Loop continues as long as 'c' is less than or equal to 10
		// c+=1: Increase 'c' by 1 after every iteration
		for(int c=1; c<=10; c+=1) {
			// (c % 2 != 0): IF c divided by 2 has a remainder NOT equal to 0...
			// This identifies odd numbers like 1, 3, 5, 7, 9
			if(c % 2 != 0) {
				System.out.println("Odd number: " + c);
			}
		}
	}
}

