package abstractionPractice;

public interface InterfaceConcept {

	int a = 10;
	int b = 100;
	int c = a + b;

	public abstract void abstractMethod();

	public default void defaultMethod() {
		System.out.println("I am defaultMethod from interface");

	}

	public static void staticMethod() {
		System.out.println("I am staticMethod from interface");

	}

}
