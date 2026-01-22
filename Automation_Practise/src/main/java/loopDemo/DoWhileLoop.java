package loopDemo;

/* * CONCEPT SUMMARY:
 * 1. DO-WHILE STRUCTURE: 
 * do { 
 * // code to execute
 * } while (condition);
 * * 2. THE "GUARANTEE":
 * The code inside a 'do-while' loop will ALWAYS run at least once, 
 * even if the condition is false from the very beginning.
 * * 3. WHEN TO USE:
 * Use this when you need to perform an action before checking if it 
 * needs to be repeated (e.g., asking a user for input).
 * * 4. SYNTAX NOTE:
 * Unlike 'for' and 'while', the 'do-while' loop MUST end with a semicolon (;) 
 * after the while condition.
 */

public class DoWhileLoop {

	public static void main(String[] args) {
		
		int a = 1; // 1. Initialization: Start at 1
		
		do {
			// 2. Execution: This code runs BEFORE the condition is checked
			System.out.println(a); 
			
			// 3. Update: Increase 'a' so the loop can eventually stop
			a++; 
		} 
		// 4. Condition: Check if we should go back to the 'do' block.
		// If a <= 5 is true, it loops again. If false, it exits.
		while(a <= 5); 

	}

}