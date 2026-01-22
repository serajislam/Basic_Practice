package inheritanceDemo;

// 'extends HierarchyParent' means ChildC inherits the variables and methods of the Parent class.
public class HierarchyChildC extends HierarchyParent{
	
	// Declares an integer variable 'hcc' and initializes it to 200. (Member of Child C)
	int hcc = 200;

	// Defines a public method specific to Child C.
	public void HierarchyChildClassC() {
		System.out.println("I am from HierarchyChildClassC");
	}

}