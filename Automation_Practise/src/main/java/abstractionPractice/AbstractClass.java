package abstractionPractice;

public abstract class AbstractClass {
	
	int a =10;
	int b;
	
	public abstract void abstractMethod();
	
	public void nonAbstractMethod() {
		
		System.out.println("I am nonAbstractMethod from AbstractClass");
		
	}

}
