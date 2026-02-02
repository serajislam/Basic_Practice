package abstractionPractice;

public class AbstractClassChild extends AbstractClassParent{
	int ac =100;
	int abc;
	
	
	@Override
	public void abstractMethod() {
		System.out.println("I am abstractMethod from parent class and implement in child class");
		
	}
	
	public void nonAbstractMethodChildClass() {
		System.out.println("I am nonAbstractMethod from AbstractClassChild");
	}
	
	

}
