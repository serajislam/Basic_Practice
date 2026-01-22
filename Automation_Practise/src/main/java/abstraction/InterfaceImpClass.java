package abstraction; 

public class InterfaceImpClass implements InterfaceConcept{ // Defines a public class named 'InterfaceImpClass' that explicitly implements the 'InterfaceConcept'.
// By implementing the interface, this class must provide an implementation for all abstract methods in the interface.


	// This method is the mandatory implementation of the abstract method 'absMeth()' defined in the 'InterfaceConcept'.
	@Override // Optional but recommended annotation indicating that this method overrides or implements a method from a supertype/interface.
	public void absMeth() { // Defines the implementation for the 'absMeth' method.
		System.out.println("I am abstract method from interface"); // Prints a message to the console when the implemented 'absMeth' is called.
		
	} // End of the 'absMeth' implementation.
	
	// This is a regular method unique to the 'InterfaceImpClass'.
	public void interfaceImpClassMeth() { // Defines a public method specific to this class.
		System.out.println("I am from Interface Implement Class"); // Prints a message to the console when this method is called.
	} // End of the 'interfaceImpClassMeth'.
	
	

} 