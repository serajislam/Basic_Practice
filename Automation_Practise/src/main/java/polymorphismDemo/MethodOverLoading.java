package polymorphismDemo;

// Declares a public class named MethodOverLoading
public class MethodOverLoading {
	
	// Declare an instance variable 'a' and initialize it to 10
	int a =10;
	// Declare an instance variable 'b' and initialize it to 20
	int b =20;
	// Declare an instance variable 'c' and initialize it to the sum of a and b (30)
	int c =a+b;
	
	// -----------------------------------------------------------------------
	// CONCEPT SUMMARY: METHOD OVERLOADING
	// 
	// Method Overloading is a feature that allows a class to have more than one 
	// method with the same name, provided they have DIFFERENT METHOD SIGNATURES.
	// 
	// The Method Signature is defined by:
	// 1. The Method Name (must be the same: 'addition')
	// 2. The number, type, and order of its parameters (must be different).
	// 
	// This is a form of Compile-time Polymorphism (or Static Polymorphism).
	// The Java compiler determines which version to call based on the arguments 
	// used during the method call.
	// -----------------------------------------------------------------------
	
	// 1. Overloaded Method: Zero-argument version
	// Signature: addition()
	public void addition() {
		// Prints the value of the instance variable 'c' (which is 30)
		System.out.println(c);
	}
	
	// 2. Overloaded Method: One integer parameter
	// Signature: addition(int)
	public void addition(int a) {
		// Prints the value of the local parameter 'a' passed to this method
		System.out.println(a);
	}
	
	// 3. Overloaded Method: One double parameter (Different parameter type from #2)
	// Signature: addition(double)
	public void addition(double a) {
		// Prints the value of the local parameter 'a' passed to this method
		System.out.println(a);
	}
	
	// 4. Overloaded Method: Two String parameters (Different number and type from #1, #2, #3)
	// Signature: addition(String, String)
	public void addition(String fName, String lName) {
		// Prints the concatenation of the two String parameters
		System.out.println(fName + lName);
	}
	
}