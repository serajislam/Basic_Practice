package inheritance;

public class HierarchyMain {

	public static void main(String[] args) {
		//calling HierarchyChildA
		HierarchyChildA HCA = new HierarchyChildA();
		HCA.additionOfHCA();
		
		//calling HierarchyChildB
		HierarchyChildB HCB = new HierarchyChildB();
		HCB.additionOfHCB();
		
		//calling HierarchyChildC
		HierarchyChildC HCC = new HierarchyChildC();
		HCC.additionOfHCC();
		
		

	}

}
