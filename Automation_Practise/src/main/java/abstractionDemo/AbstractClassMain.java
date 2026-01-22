package abstractionDemo;

public class AbstractClassMain {

	public static void main(String[] args) {
		
		// ----------------------------------------------------------------------------------
		// CONCEPT SUMMARY: INSTANTIATION
		// You cannot do: AbstractClassParent obj = new AbstractClassParent(); 
		// because the parent is abstract. You MUST instantiate the child class.
		// ----------------------------------------------------------------------------------
		
		// Creates an object of the child class
		AbstractClassChild acc = new AbstractClassChild();
		
		// Calls the method that was implemented in the Child class.
		acc.abstractMethod();
		
		// Calls the non-abstract method inherited from the Parent class.
		acc.nonAbstractMethod();
		
		// Calls the child's own specific method.
		acc.abstractChildClassOwnMethod();
		
		// Accesses and prints the variable 'a' inherited from the parent.
		System.out.println(acc.a); // Output: 10
		
		// Assigns a value to the inherited variable 'b' and prints it.
		System.out.println(acc.b = 20); // Output: 20
	}
}