package inheritance;

public class SingleInheritanceMain {

	public static void main(String[] args) {
		
		
		SingleInheritanceChild sic = new SingleInheritanceChild();
		
		sic.parentClassMeth();
		sic.childClassMeth();
		System.out.println(sic.cc);

	}

}
