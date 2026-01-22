package abstractionDemo;

// ----------------------------------------------------------------------------------
// CONCEPT SUMMARY: INTERFACE
// 1. An Interface is a blueprint of a class. It specifies WHAT a class must do, 
//    but not HOW it does it.
// 2. It is used to achieve 100% Abstraction and Multiple Inheritance in Java.
// 3. You cannot create an object (instantiate) of an interface.
// ----------------------------------------------------------------------------------
public interface InterfaceConcept {

	// ----------------------------------------------------------------------------------
	// CONCEPT SUMMARY: INTERFACE VARIABLES
	// Variables in an interface are implicitly 'public static final'.
	// - public: Accessible from anywhere.
	// - static: Belongs to the interface, not an object.
	// - final: The value cannot be changed once assigned (must be initialized).
	// ----------------------------------------------------------------------------------
	int a = 20;
	int b = 30;
	int c = a + b;

	// This is an Abstract Method. It has no body. 
	// It is implicitly 'public' and 'abstract'.
	public void abstractMethod();

	
	// ----------------------------------------------------------------------------------
	// CONCEPT SUMMARY: DEFAULT METHODS (Java 8+)
	// Default methods allow you to add new functionality to interfaces without 
	// breaking the classes that already implement the interface.
	// ----------------------------------------------------------------------------------
	public default void defaultMehtod() {
		System.out.println("I am default method in interface");
	}

	// ----------------------------------------------------------------------------------
	// CONCEPT SUMMARY: STATIC METHODS (Java 8+)
	// Static methods in an interface are similar to static methods in classes. 
	// They can be called using the Interface name and do not require an object.
	// ----------------------------------------------------------------------------------
	public static void staticMehtod() {
		System.out.println("I am static method in interface");
	}
}