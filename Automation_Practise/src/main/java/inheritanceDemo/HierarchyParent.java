package inheritanceDemo;

public class HierarchyParent {
	
	// Declares an integer variable 'hp' and initializes it to 100.
	// This variable will be inherited by HierarchyChildA, HierarchyChildB, and HierarchyChildC.
	int hp = 100;
	
	// Defines a public method that prints a message indicating it's from the Parent class.
	// This method will be inherited by all three child classes.
	public void HierarchyParentClass() {
		System.out.println("I am from HierarchyParentClass ");
	}

}