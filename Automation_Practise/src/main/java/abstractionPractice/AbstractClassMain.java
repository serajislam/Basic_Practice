package abstractionPractice;

public abstract class AbstractClassMain {

	public static void main(String[] args) {
		
		AbstractClassChild ac = new AbstractClassChild();
		ac.nonAbstractMethod();
		ac.nonAbstractMethodChildClass();
		
		System.out.println("Parent class: " + ac.a);
		System.out.println("Parent class: " + (ac.b =20));
		
		System.out.println("-------------------------");
		System.out.println("Child class: " + (ac.abc =200));
		System.out.println("Child class: " + ac.ac);
		

	}

}
