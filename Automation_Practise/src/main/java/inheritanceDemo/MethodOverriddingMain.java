package inheritanceDemo;

// The Main execution class
public class MethodOverriddingMain {
	
	public static void main(String[] args) {
		
		// Creates an object of the child class.
		// Since we use the Child type for the reference, all inherited and overridden 
		// methods/variables are accessible.
		MethodOverriddingChild moc = new MethodOverriddingChild();
		
		// Calls MethodOverriddingExm1:
		// The Child's overridden version is executed (Runtime Polymorphism).
		moc.MethodOverriddingExm1(); // Output: MethodOverriddingExm1 addition: 30 (from Child)
		System.out.println("---------------------------------");
		
		// Calls MethodOverriddingExm2:
		// The Child's overridden version is executed.
		moc.MethodOverriddingExm2(); // Output: MethodOverriddingExm2 substraction: 40 (from Child)
		System.out.println("---------------------------------");
		
		// Calls superKeywordExm:
		// The Child's version runs first (Output: 100), then the 'super' call inside 
		// the Child's method executes the Parent's version (Output: 10).
		moc.superKeywordExm();
		System.out.println("---------------------------------");
		
		// Calls a method that was NOT overridden:
		// The Parent's unique method is inherited and runs normally.
		moc.MethodOverriddingParenClassOwnMethod(); // Output: multiplication: 100 (from Parent)
		System.out.println("---------------------------------");
		
		// Calls the Child's own unique method.
		moc.MethodOverriddingChildClassOwnMethod(); // Output: multiplication 100 (from Child)
		System.out.println("---------------------------------");
		
		// Demonstrates 'this' and 'super' for variables, accessing all three levels 
		// (local, child instance, parent instance) of the 'colour' variable.
		moc.varOverridingAndSuperkeywordUses(); // Outputs: Black, then white
		
	}
	
}