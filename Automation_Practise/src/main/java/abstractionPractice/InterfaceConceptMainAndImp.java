package abstractionPractice;

public class InterfaceConceptMainAndImp implements InterfaceConcept{

	public static void main(String[] args) {
		
		InterfaceConceptMainAndImp icc = new InterfaceConceptMainAndImp();
		icc.abstractMethod();
		icc.defaultMethod();
		InterfaceConcept.staticMethod();
		System.out.println(InterfaceConcept.c);
		icc.interfaceConceptMainAndImpOwnMethod();
		
		

	}

	@Override
	public void abstractMethod() {
		System.out.println("I am abstractMethod from interface");
		
	}
	
	public void interfaceConceptMainAndImpOwnMethod() {
		System.out.println("I am InterfaceConceptMainAndImpOwnMethod");
		
	}

}
