package inheritanceDemo;

public class SingleInheritanceMain {

	public static void main(String[] args) {
		
		// Creates an object/instance of the Child class.
		// This single object 'sic' has access to all members of both Parent and Child classes.
		SingleInheritanceChild sic = new SingleInheritanceChild();
		
		// --- Accessing Members from SingleInheritanceParent (Inherited) ---
		// Accesses and prints the value of 'parentA', which is inherited from the Parent class.
		System.out.println("Parent class variable: " + sic.parentA);
		// Accesses and prints the value of 'parentB', which is inherited from the Parent class.
		System.out.println("Parent class variable: " + sic.parentB);
		// Calls the 'ParentClassMethod', which is inherited from the Parent class.
		sic.ParentClassMethod();
		
		System.out.println("----------------------------");
		
		// --- Accessing Members from SingleInheritanceChild (Own Members) ---
		// Accesses and prints the value of 'childA', which belongs directly to the Child class.
		System.out.println("Child class variable: " + sic.childA);
		// Accesses and prints the value of 'childB', which belongs directly to the Child class.
		System.out.println("Child class variable: " + sic.childB);
		// Calls the 'ChildClassMethod', which belongs directly to the Child class.
		sic.ChildClassMethod();

	}

}