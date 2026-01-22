package inheritanceDemo;

// Defines the Child Class, inheriting all public/protected members of the Parent.
public class MethodOverriddingChild extends MethodOverriddingParent {

	// ----------------------------------------------------------------------------------
	// CONCEPT SUMMARY: METHOD OVERRIDING (Runtime Polymorphism)
	// 
	// Method Overriding is a feature that allows a child class to provide a specific 
	// implementation for a method that is already provided by one of its parent classes.
	// 
	// Rules for Overriding:
	// 1. Method signature (name, parameters) must be exactly the same.
	// 2. Return type must be the same (or a subtype - Covariant Return Type).
	// 3. Access modifier cannot be more restrictive than the parent's.
	// 
	// When the method is called on a Child object, the Child's version always runs 
	// (Polymorphism decided at runtime).
	// ----------------------------------------------------------------------------------
	
	// METHOD OVERRIDING: This method overrides the parent's MethodOverriddingExm1.
	public void MethodOverriddingExm1() {
		int a = 20;
		int b = 10;
		int c = a + b;
		// When called on a Child object, this version runs.
		System.out.println("MethodOverriddingExm1 addition: " + c); // Output: 30
	}

	// METHOD OVERRIDING: This method overrides the parent's MethodOverriddingExm2.
	public void MethodOverriddingExm2() {
		int a = 50;
		int b = 10;
		int c = a - b;
		System.out.println("MethodOverriddingExm2 substraction: " + c); // Output: 40
	}

	// Child's own unique method (Only available in the Child class)
	public void MethodOverriddingChildClassOwnMethod() {
		int a = 10;
		int b = 10;
		int c = a * b;
		System.out.println("MethodOverriddingChildClassOwnMethod multiplication " + c); // Output: 100
	}

	// VARIABLE SHADOWING: This variable 'colour' hides the parent's 'colour' variable.
	String colour = "Black";
	

	// Demonstrates 'this' and 'super' for variables.
	public void varOverridingAndSuperkeywordUses() {
		// A LOCAL variable 'colour', which hides the child's INSTANCE member 'colour'.
		String colour = "White"; 
		
		// ----------------------------------------------------------------------------------
		// CONCEPT SUMMARY: 'this' Keyword
		// 
		// 'this' is a reference variable that refers to the CURRENT object (MethodOverriddingChild).
		// Purpose: Used to access the current object's INSTANCE members, primarily to 
		// distinguish them from local variables with the same name.
		// Uses 'this.colour' to refer to the INSTANCE variable of the child class ("Black").
		System.out.println("I am from child class variable using this keyword: " + this.colour); // Output: Black
		
		// ----------------------------------------------------------------------------------
		// CONCEPT SUMMARY: 'super' Keyword
		// 
		// 'super' is a reference variable used to refer to the IMMEDIATE PARENT CLASS object.
		// Purpose: Used to access parent class members that have been overridden (methods) 
		// or shadowed (variables) in the child class.
		// Uses 'super.colour' to refer to the SHADOWED variable in the parent class ("white").
		System.out.println("I am from parent class variable by using super keyword: " + super.colour); // Output: white
	}

	// METHOD OVERRIDING: This method overrides the parent's superKeywordExm.
	public void superKeywordExm() {
		int a = 1000;
		int b = 10;
		int c = a / b;

		// 1. Execute the Child's logic first.
		System.out.println("I am from child class superKeywordExm divition : " + c); // Output: 100
		
		// 2. Call the Parent's logic using 'super'.
		
		// Use of 'super' for methods:
		// When a method is overridden, 'super.methodName()' is the *only* way 
		// to explicitly call the implementation of that method from the immediate parent class.
		super.superKeywordExm(); // Calls Parent's version (Output: 10)
	}

}