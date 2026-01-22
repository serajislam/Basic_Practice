package abstraction;

public abstract class AbstractClassParent {
	
	// abstract class can have abstract & non abstract method
	// abstract method. no implementation
	 abstract void absClassAbsMeth();
	
	// abstract class can have declear variable assign value
	//can have only declear variable
	int a = 10;
	int b;
	
	// non-abstract method. with implementation
	public void nonAbsMeth() {
		System.out.println("I am non-abstract method from abstract class");
	}
	
	

}
