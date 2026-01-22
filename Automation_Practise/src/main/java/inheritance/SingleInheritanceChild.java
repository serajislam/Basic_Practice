package inheritance;

public class SingleInheritanceChild extends SingleInheritanceParent{

	int cc  = 5;
	int cc1 = 10;
	int ccAdd = cc+cc1;
	
	public void childClassMeth() {
		System.out.println("I am from child class " + ccAdd);
	}
}
