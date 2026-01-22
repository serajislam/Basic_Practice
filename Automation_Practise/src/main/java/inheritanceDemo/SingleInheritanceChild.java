package inheritanceDemo;

// 'extends SingleInheritanceParent' means the Child class inherits the variables and methods of the Parent class.
public class SingleInheritanceChild extends SingleInheritanceParent{
	
	// Declares an integer variable 'childA' and initializes it to 10. (Member of Child)
	int childA = 10;
	
	// Declares an integer variable 'childB' and initializes it to 30. (Member of Child)
	int childB = 30;
	
	// Defines a public method that prints a message indicating it's from the Child class. (Member of Child)
	public void ChildClassMethod() {
		System.out.println("I am from Child class");
	}
	

}