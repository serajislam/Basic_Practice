package abstraction;

public interface InterfaceConcept { 
	
	//variable r final and static by default in interface
	// must be declare variable & assign value
	
	int a = 10; // Declares a public, static, and final integer variable 'a' and initializes it to 10.
	int b= 20; // Declares a public, static, and final integer variable 'b' and initializes it to 20.
	
	// abstract method(can not have body/signature)
	// Methods without a body in an interface are implicitly public and abstract.
	public void absMeth(); // Declares a public abstract method named 'absMeth' that must be implemented by any class that implements this interface.
	
	//default method.
	// must need to use default keyword
	// can have body/signature 
	 default void defMeth() // Defines a public method named 'defMeth' with the 'default' keyword, allowing it to have a body.
	{
		System.out.println("I am default method in interface"); // Prints a message to the console when 'defMeth' is called.
	} 
	 
	//static method
	// must need to use static keyword
	// can have body/signature 
	 public static void staMeth() // Defines a public static method named 'staMeth' with the 'static' keyword.
		{
			System.out.println("I am static method in interface"); // Prints a message to the console when 'staMeth' is called (called directly on the interface).
		} 
	

} 