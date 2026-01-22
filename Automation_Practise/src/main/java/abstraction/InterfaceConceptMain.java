package abstraction;

public class InterfaceConceptMain { 

	public static void main(String[] args) { 
/*
		// This section demonstrates accessing methods and variables using the concrete implementation class reference.
		
		// creating object of implemented class
		InterfaceImpClass IC = new InterfaceImpClass(); // Creates a reference 'IC' of the implementation class and instantiates it.
		
		// abstract methhod
		IC.absMeth(); // Calls the implemented abstract method through the object.
		
		// default method
		IC.defMeth(); // Calls the default method inherited from the interface through the object.
		
		// calling static method by interface name then method name
		// best practice to call static method by class or interface name
		InterfaceConcept.staMeth(); // Calls the static method directly using the interface name (preferred way).
		
		// own method from inter face implementation class
		IC.interfaceImpClassMeth(); // Calls a method specific to the implementation class.
		
		// calling variable from interface through object
		System.out.println(IC.a + IC.b); // Accesses the static interface variables through the object and prints their sum.
		
		// calling variable by interface name then method name
		// best practice to call static variable by class or interface name
		System.out.println(InterfaceConcept.a + InterfaceConcept.b); // Accesses the static interface variables directly using the interface name (preferred way).
*/

		// This section demonstrates accessing methods and variables using the Interface reference (Polymorphism/Abstraction).
		
		// creating object ref variable of interface but initiating implemented class to achieve Abstrsction
		// This is polymorphism: the reference type is the Interface, and the object type is the Implementation Class.
		InterfaceConcept IC = new InterfaceImpClass(); // Creates a reference 'IC' of the Interface type and instantiates the implementation class.
		
		// abstract methhod
		IC.absMeth(); // Calls the implemented abstract method through the Interface reference.
		
		// default method
		IC.defMeth(); // Calls the default method through the Interface reference.
		
		// calling static method by interface name then method name
		// best practice to call static method by class or interface name
		InterfaceConcept.staMeth(); // Calls the static method directly using the interface name (Static methods cannot be called via an interface reference).
		
		// own method from inter face implementation class
		// cann not access when creating object ref variable of interface but initiating implemented class
		//because this method does not belongs to interface.
		// interface method & variablr can be call only when object ref variable of interface but initiating implemented class
		// The following line is commented out because 'interfaceImpClassMeth()' is not defined in 'InterfaceConcept'.
		// The interface reference 'IC' can only see methods defined in the 'InterfaceConcept' interface.
		//IC.interfaceImpClassMeth();
		
		// calling variable from interface through object
		System.out.println(IC.a + IC.b); // Accesses the static interface variables through the interface reference and prints their sum.
		
		// calling variable by interface name then method name
		// best practice to call static variable by class or interface name
		System.out.println(InterfaceConcept.a + InterfaceConcept.b); // Accesses the static interface variables directly using the interface name.

	} 

} 