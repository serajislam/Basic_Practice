package inheritance; 
public interface MultipleInheritanceB { // Defines a second public interface named MultipleInheritanceB.
                                          // This interface is independent of 'MultipleInheritanceA'.
	
	void B(); // This is an abstract method declaration. 
               // Any class that implements *this* interface must provide 
               // a concrete public implementation (body) for a method 
               // named 'B' that takes no arguments and returns nothing (void).

} 