package abstractionDemo;

// A class uses the 'implements' keyword to use an interface.
// This class MUST provide the implementation for the 'abstractMethod'.
public class InterfaceImplementClass implements InterfaceConcept {

	// Providing the 'How' for the abstract method defined in the interface.
	public void abstractMethod() {
		System.out.println("I am abstractMethod from interface");
	}

	// This is a unique method belonging only to this implementation class.
	public void InterfaceImplementClassOwnMethod() {
		System.out.println("I am from InterfaceImplementClassOwnMethod");
	}
}