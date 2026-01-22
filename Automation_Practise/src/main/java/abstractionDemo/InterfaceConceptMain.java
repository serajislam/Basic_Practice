package abstractionDemo;

public class InterfaceConceptMain {

	public static void main(String[] args) {
		
		// Create an object of the implementation class.
		InterfaceImplementClass iic = new InterfaceImplementClass();
		
		// 1. Calling the overridden abstract method.
		iic.abstractMethod();
		
		// 2. Calling the default method (inherited automatically from the interface).
		iic.defaultMehtod();
		
		// 3. Calling the class's own unique method.
		iic.InterfaceImplementClassOwnMethod();
		
		// 4. Calling the STATIC method.
		// Note: Static methods are called using the Interface Name, not the object.
		InterfaceConcept.staticMehtod();
		
		// 5. Accessing the interface variable.
		// Since variables are static, we access them via the Interface Name.
		System.out.println(InterfaceConcept.c); // Output: 50
		
	}
}