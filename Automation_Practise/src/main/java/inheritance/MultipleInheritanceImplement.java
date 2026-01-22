package inheritance; 



public class MultipleInheritanceImplement // Defines a public class named MultipleInheritanceImplement.
    extends MultipleInheritanceParent     // **Single Inheritance:** It inherits fields and methods from 
                                          // the class MultipleInheritanceParent (the one with method P()).
    implements MultipleInheritanceA,      // **Multiple Inheritance of Type:** It adopts the contract 
               MultipleInheritanceB {     // from both interface A and interface B.

	@Override // An annotation indicating this method overrides or implements a method 
	public void B() { // Provides the required concrete implementation for the abstract method B() 
                      // defined in the MultipleInheritanceB interface.
		
		System.out.println("I am B from MultipleInheritanceB interface");
	}


    // @Override is optional here but good practice, as it implements an interface method.
	public void A() { // Provides the required concrete implementation for the abstract method A() 
                      // defined in the MultipleInheritanceA interface.
		
		System.out.println("I am A from MultipleInheritanceA interface");
		
	}
	
	public void C() { // Defines a method C() specific to this class.
		
		System.out.println("I am C from MultipleInheritanceImplement class");
		
	}

} 