package abstractionPractice;

public class AbstractClassMain extends AbstractClass{

	public static void main(String[] args) {
		
		AbstractClassMain a = new AbstractClassMain();
		a.abstractMethod();
		a.nonAbstractMethod();
		a.nonAbstractclassOwnMethod();
		System.out.println(a.a);
		System.out.println(a.b=50);
		

	}

	@Override
	public void abstractMethod() {
		System.out.println("I am abstractMethod from AbstractClass");
		
	}
	
	public void nonAbstractclassOwnMethod() {
		System.out.println("I am nonAbstractclassOwnMethod");
		
	}

}
