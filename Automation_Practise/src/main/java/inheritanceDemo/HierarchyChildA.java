package inheritanceDemo;

// 'extends HierarchyParent' means ChildA inherits the variables and methods of the Parent class.
public class HierarchyChildA extends HierarchyParent{

	// Declares an integer variable 'hca' and initializes it to 40. (Member of Child A)
	int hca = 40;

	// Defines a public method specific to Child A.
	public void HierarchyChildClassA() {
		System.out.println("I am from HierarchyChildClassA");
	}

}