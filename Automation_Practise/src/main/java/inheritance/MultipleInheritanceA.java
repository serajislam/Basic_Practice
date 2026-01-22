package inheritance; 

public interface MultipleInheritanceA { // Defines a public interface named MultipleInheritanceA.
                                          // Interfaces are blueprints for classes and a key part of Java's 
                                          // polymorphism and abstraction features.
	
	void A(); // This is an abstract method declaration. 
               // It means any class that "implements" this interface 
               // must provide a concrete public implementation (body) for a 
               // method named 'A' that takes no arguments and returns nothing (void).
               // By default, methods in an interface are public and abstract.

} 