package abstractionPractice;

public interface InterfaceConcept {
	
	int a =10;
	int b=20;
	int c=a+b;
	
	public void abstractMthod();
	
	public default void defMethod() {
		System.out.println("I am default method fron interface");
		
	}
	
	public static void staticMethod() {
		System.out.println("I am static method fron interface");
		
	}

}
