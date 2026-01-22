package loopDemo;

/* * SELECTION GUIDE:
 * * USE A 'FOR' LOOP WHEN:
 * - You know exactly how many times the loop should run.
 * - You are iterating through a specific range (e.g., 1 to 100).
 * - You want to keep the counter variable (i, a, b) private to the loop.
 * * USE A 'WHILE' LOOP WHEN:
 * - You DON'T know how many times the loop will run.
 * - The loop depends on a condition being met (e.g., "Keep playing until the user clicks Quit").
 * - The increment depends on complex logic inside the loop.
 */

/* * CONCEPT SUMMARY:
 * 1. WHILE LOOP STRUCTURE: 
 * - initialization (e.g., int a = 1) happens BEFORE the loop.
 * - while(condition) checks if the loop should run.
 * - update (e.g., a++) must happen INSIDE the code block.
 * * 2. FLOW:
 * - If the condition is false at the very start, the code inside never runs.
 * - If you forget the update (a++), the loop runs forever (Infinite Loop).
 * * 3. LOGIC:
 * - % 2 == 0: Checks for even (divisible by 2).
 * - % 2 != 0: Checks for odd (not divisible by 2).
 */

public class WhileLoop {

	public static void main(String[] args) {

		// --- BASIC WHILE LOOP ---
		// Use this if 'a' might be updated by different logic inside the block.
		int a = 1; 
		while (a <= 5) { 
			System.out.println(a); 
			a++; 
		}

		System.out.println("--------------------");

		// --- EVEN NUMBER WHILE LOOP ---
		// Good for situations where the starting point (b) is set by a user or another process.
		int b = 2; 
		while (b <= 5) { 
			if (b % 2 == 0) {
				System.out.println("Even number: " + b);
			}
			b += 2; 
		}

		System.out.println("--------------------");

		// --- ODD NUMBER WHILE LOOP ---
		// We use while here to check every single number (c+=1) 
		// but only act if the condition (c % 2 != 0) is met.
		int c = 1; 
		while (c <= 5) { 
			if (c % 2 != 0) {
				System.out.println("Odd number: " + c);
			}
			c += 1; 
		}
	}
}