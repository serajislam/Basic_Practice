package abstractionDemo;

// ----------------------------------------------------------------------------------
// CONCEPT SUMMARY: ABSTRACT CLASS
// 1. An Abstract Class is a restricted class that cannot be used to create objects.
// 2. It serves as a blueprint for other classes to inherit from.
// 3. It can contain both 'abstract methods' (no body) and 'regular methods' (with body).
// ----------------------------------------------------------------------------------
public abstract class AbstractClassParent {
	
	// Abstract classes can have variables with assigned values.
	int a = 10;
	
	// Abstract classes can also have declared variables without an initial value.
	int b;
	
	// ----------------------------------------------------------------------------------
	// CONCEPT SUMMARY: ABSTRACT METHOD
	// An abstract method is a method that is declared without an implementation 
	// (without braces, and followed by a semicolon). 
	// The implementation "HOW it works" is handled by the subclass.
	// ----------------------------------------------------------------------------------
	public abstract void abstractMethod();
	
	
	// This is a non-abstract (concrete) method. 
	// It has a body { ... } and provides shared logic for all subclasses.
	public void nonAbstractMethod() {
		System.out.println("I am nonAbstractMethod from AbstractClassParent");
	}
}