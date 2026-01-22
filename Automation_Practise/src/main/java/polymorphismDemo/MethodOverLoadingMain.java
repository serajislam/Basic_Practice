package polymorphismDemo;

// Declares a public class named MethodOverLoadingMain
public class MethodOverLoadingMain {

	// The main method where program execution begins
	public static void main(String[] args) {

		// Creates a new object (instance) of the MethodOverLoading class
		MethodOverLoading moc = new MethodOverLoading();

		// Calls the 'addition()' method with no arguments (uses the zero-argument
		// version)

		moc.addition();

		// Calls the 'addition(double a)' method (uses the double-parameter version)
		moc.addition(20.90);

		// Calls the 'addition(int a)' method (uses the integer-parameter version)
		moc.addition(20);

		// Calls the 'addition(String fName, String lName)' method (uses the two-string
		// version)

		moc.addition("Satveek ", " Islam");

	}

}