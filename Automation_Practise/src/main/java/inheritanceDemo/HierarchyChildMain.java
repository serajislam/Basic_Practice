package inheritanceDemo;

public class HierarchyChildMain {

	public static void main(String[] args) {

		// --- Demonstrating HierarchyChildC ---
		// Creates an object of HierarchyChildC.
		HierarchyChildC hcc = new HierarchyChildC();
		// Accesses its own variable (hcc) and prints it.
		System.out.println(hcc.hcc);
		// Calls the inherited method from the Parent (HierarchyParentClass).
		hcc.HierarchyParentClass();
		// Calls its own method.
		hcc.HierarchyChildClassC();

		System.out.println("--------------------------------------");

		// --- Demonstrating HierarchyChildA ---
		// Creates an object of HierarchyChildA.
		HierarchyChildA hca = new HierarchyChildA();
		// Accesses its own variable (hca) and prints it.
		System.out.println(hca.hca);
		// Calls the inherited method from the Parent (HierarchyParentClass).
		hca.HierarchyParentClass();
		// Calls its own method.
		hca.HierarchyChildClassA();
		

		System.out.println("--------------------------------------");

		// --- Demonstrating HierarchyChildB ---
		// Creates an object of HierarchyChildB.
		HierarchyChildB hcb = new HierarchyChildB();
		// Accesses its own variable (hcb) and prints it.
		
		System.out.println(hcb.hcb);
		// Calls the inherited method from the Parent (HierarchyParentClass).
		hcb.HierarchyParentClass();
		// Calls its own method.
		hcb.HierarchyChildClassB();

	}

}