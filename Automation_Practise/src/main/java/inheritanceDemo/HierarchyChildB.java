package inheritanceDemo;

// 'extends HierarchyParent' means ChildB inherits the variables and methods of the Parent class.
public class HierarchyChildB extends HierarchyParent{
	
	// Declares an integer variable 'hcb' and initializes it to 50. (Member of Child B)
	int hcb = 50;

	// Defines a public method specific to Child B.
	public void HierarchyChildClassB() {
		System.out.println("I am from HierarchyChildClassB");
	}

}