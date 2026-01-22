package inheritancePractice;

public class HierarchyInheritanceMain {

	public static void main(String[] args) {

		// calling extends HierarchyInheritanceChildA class

		HierarchyInheritanceChildA a = new HierarchyInheritanceChildA();
		a.hierarchyInheritanceParent();
		a.hierarchyInheritanceChildAMethod();
		System.out.println(a.c);

		System.out.println("-------------------------------------------------");
		
		// calling extends HierarchyInheritanceChildB class
		HierarchyInheritanceChildB b = new HierarchyInheritanceChildB();
		b.hierarchyInheritanceParent();
		b.hierarchyInheritanceChildBMethod();
		System.out.println(b.c);

		System.out.println("-------------------------------------------------");
		
		// calling extends HierarchyInheritanceChildC class
		HierarchyInheritanceChildC c = new HierarchyInheritanceChildC();
		c.hierarchyInheritanceParent();
		c.hierarchyInheritanceChildCMethod();
		System.out.println(c.c);

	}

}
