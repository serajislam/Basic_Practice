package inheritance; 

public class MultipleInheritanceMain { 

	public static void main(String[] args) { // The main method—the starting point for the Java Virtual Machine (JVM).
		
        // 1. Instantiation: Creates a new object (instance) of the 
        //    MultipleInheritanceImplement class and assigns it to the 
        //    reference variable MI.
		MultipleInheritanceImplement MI = new MultipleInheritanceImplement();
		
        // 2. Method Calls: The object MI can call all four methods because 
        //    it inherited/implemented them from different sources.
        
        // Calls the method implemented from the MultipleInheritanceA interface
		MI.A(); 
        
        // Calls the method implemented from the MultipleInheritanceB interface
		MI.B(); 
        
        // Calls the method defined directly within the MultipleInheritanceImplement class
		MI.C(); 
        
        // Calls the method inherited from the MultipleInheritanceParent class 
        // via the 'extends' keyword.
		MI.P(); 

	} 

} 