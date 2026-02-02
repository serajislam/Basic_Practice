package abstractionPractice;

public abstract class AbstractClassParent {
	
	int a=20;
	int b;
	
	public abstract void abstractMethod();
	
	public void nonAbstractMethod() {
		System.out.println("I am nonAbstractMethod from AbstractClassParent");
	}

}
