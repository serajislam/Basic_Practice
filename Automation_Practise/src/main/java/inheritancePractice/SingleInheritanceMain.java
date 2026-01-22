package inheritancePractice;

public class SingleInheritanceMain {

	public static void main(String[] args) {
		SingleInheritanceChild sic = new SingleInheritanceChild();
		
		sic.singleInheritanceParentClass();
		sic.singleInheritanceChildClassOwnMethod();
		System.out.println("I am from parent class variable: " + sic.c);

	}

}
