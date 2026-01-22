package abstraction;

public class AbstractClassMain {

	public static void main(String[] args) {
		
		AbstractClassChild AC = new AbstractClassChild();
		//calling abstract method from abstract class
		AC.absClassAbsMeth();
		
		//calling non-abstract method from abstract class
		AC.nonAbsMeth();
		
		//calling declear variable assign value from abstract class
		System.out.println("I am declear variable assign value from abstract class " + AC.a);
		
		//calling declear variable & assign value here from abstract class
		System.out.println("I am undeclear variable assign value here from abstract class " + (AC.b=20));
		
		//calling abstract child class own method
		AC.abdChildClassOwnMeth();
	}

}
