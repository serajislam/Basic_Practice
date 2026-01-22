package inheritanceDemo;

// Defines the Parent Class in the inheritance hierarchy.
public class MethodOverriddingParent {
	
	// --- Start of Methods Intended for Overriding ---
	
	// Method 1 (Will be Overridden in the child class)
	public void MethodOverriddingExm1() {
		int a = 20;
		int b = 10;
		int c = a + b;
		System.out.println("MethodOverriddingExm1 addition: " + c); // Output: 30
	}

	// Method 2 (Will be Overridden in the child class)
	public void MethodOverriddingExm2() {
		int a = 50;
		int b = 10;
		int c = a - b;
		System.out.println("MethodOverriddingExm2 substraction: " + c); // Output: 40
	}
	
	// --- End of Methods Intended for Overriding ---

	// Parent's own unique method (Not overridden in the child class, only inherited)
	public void MethodOverriddingParenClassOwnMethod() {
		int a = 10;
		int b = 10;
		int c = a * b;
		System.out.println("MethodOverriddingParenClassOwnMethod multiplication: " + c); // Output: 100
	}

	// ----------------------------------------------------------------------------------
	// CONCEPT SUMMARY: VARIABLE SHADOWING
	// 
	// When a child class declares an instance variable with the exact same name 
	// as an instance variable in the parent class, the child's variable 'hides' 
	// or 'shadows' the parent's variable. This is NOT Method Overriding, as variables 
	// cannot be overridden. The child's variable will be used by default.
	// ----------------------------------------------------------------------------------
	
	// Parent's instance variable 'colour'. This will be shadowed in the child class.
	String colour = "white";

	// Method intended to demonstrate 'super' keyword for methods. (Will be Overridden)
	public void superKeywordExm() {
		int a = 100;
		int b = 10;
		int c = a / b;

		System.out.println("I am from parent class superKeywordExm divition : " + c); // Output: 10
	}
}