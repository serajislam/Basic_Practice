package inheritance;

public class SingleInheritanceParent {

	int pc  = 10;
	int pc1 = 20;
	int pcAdd = pc+pc1;
	
	public void parentClassMeth() {
		System.out.println("I am from Parent class " + pcAdd);
	}
	
}
