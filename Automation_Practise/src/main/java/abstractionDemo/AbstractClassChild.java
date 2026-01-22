package abstractionDemo;

// This is a "Concrete Class" because it extends the abstract parent and 
// implements all inherited abstract methods.
public class AbstractClassChild extends AbstractClassParent {

	// IMPLEMENTATION: Here, the child class provides the code for the parent's abstract method.
	// This is mandatory unless the child class is also abstract.
	public void abstractMethod() {
		System.out.println("I am abstractMethod from AbstractClassParent");
	}
	
	// This is a unique method that belongs only to the AbstractClassChild.
	public void abstractChildClassOwnMethod() {
		System.out.println("I am from abstractChildClassOwnMethod");
	}
}