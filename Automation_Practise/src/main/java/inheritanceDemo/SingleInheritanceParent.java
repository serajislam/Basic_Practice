package inheritanceDemo;

public class SingleInheritanceParent {
	
	// Declares an integer variable 'parentA' and initializes it to 40.
	// This variable will be inherited by the Child class.
	int parentA = 40;
	
	// Declares an integer variable 'parentB' and initializes it to 60.
	// This variable will be inherited by the Child class.
	int parentB = 60;
	
	// Defines a public method that prints a message indicating it's from the Parent class.
	// This method will be inherited by the Child class.
	public void ParentClassMethod() {
		System.out.println("I am from Parent class");
	}

}