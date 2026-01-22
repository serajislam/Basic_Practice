package dataTypesAndVariableDemo;

/**
 * High-Level Summary:
 * This class demonstrates the three levels of variable scope in Java:
 * 1. Instance Variables: Unique to each object (on the Heap).
 * 2. Static Variables: Shared by the entire class (in the Method Area).
 * 3. Local Variables: Temporary variables inside methods (on the Stack).
 */
public class DataTypeAndVariable {

	/*
	 * SECTION 1: INSTANCE VARIABLES (Global to the Object)
	 * These are declared inside the class but outside any method.
	 * They require an object (instance) to be created before they can be accessed.
	 */
	int ga = 10;
	short gs = 15;
	byte gb = 20;
	float gf = (float) 25.20; // Type casting from double to float
	double gd = 30.99;
	char gc ='a';
	boolean gbl = true;
	String gst = "Hello";

	public static void main(String[] args) {
		
		// Create an object 'lc' to access non-static (instance) members
		DataTypeAndVariable lc = new DataTypeAndVariable();
		
		/*
		 * ACCESSING INSTANCE VARIABLES
		 * We use the object reference 'lc' to reach these variables.
		 */
		System.out.println(lc.ga);
		System.out.println(lc.gs);
		System.out.println(lc.gb);
		System.out.println(lc.gf);
		System.out.println(lc.gd);
		System.out.println(lc.gc);
		System.out.println(lc.gbl);
		System.out.println(lc.gst);
		
		System.out.println("--------End Of Instance Variable-----------");
		
		/*
		 * ACCESSING STATIC VARIABLES
		 * These belong to the Class itself. Best practice is to use 'ClassName.variable'.
		 */
		System.out.println(DataTypeAndVariable.a);
		System.out.println(DataTypeAndVariable.s);
		System.out.println(DataTypeAndVariable.b);
		System.out.println(DataTypeAndVariable.f);
		System.out.println(DataTypeAndVariable.d);
		System.out.println(DataTypeAndVariable.c);
		System.out.println(DataTypeAndVariable.bl);
		System.out.println(DataTypeAndVariable.st);
		
		// Calling a static method directly via the class
		DataTypeAndVariable.staticMethod();
		
		System.out.println("-------End Of Static Variable & method-----------");
		
		// Calling an instance method using our object 'lc'
		lc.localVariable();
		System.out.println("-------End Of local Variable -----------");

	}
	
	/**
	 * Instance Method: Demonstrates LOCAL VARIABLES.
	 * Variables declared here are "born" when the method is called and 
	 * "die" when the method finishes.
	 */
	public void localVariable() {
		
		int a = 10;
		short s = 15;
		byte b = 20;
		float f = (float) 25.20;
		double d = 30.99;
		char c ='a';
		boolean bl = true;
		String st = "Hello";
		
		System.out.println(a);
		System.out.println(s);
		System.out.println(b);
		System.out.println(f);
		System.out.println(d);
		System.out.println(c);
		System.out.println(bl);
		System.out.println(st);
	}
	
	/*
	 * SECTION 2: STATIC VARIABLES (Class Level)
	 * There is only ONE copy of these variables, no matter how many 
	 * objects you create.
	 */
	static int a = 10;
	static short s = 15;
	static byte b = 20;
	static float f = (float) 25.20;
	static double d = 30.99;
	static char c ='a';
	static boolean bl = true;
	static String st = "Hello";
	
	/**
	 * Static Method: Can only directly access other static members.
	 * It also contains its own local variables.
	 */
	public static void staticMethod() {
		int a = 10;
		short s = 15;
		byte b = 20;
		float f = (float) 25.20;
		double d = 30.99;
		char c ='a';
		boolean bl = true;
		String st = "Hello";
		
		System.out.println(a);
		System.out.println(s);
		System.out.println(b);
		System.out.println(f);
		System.out.println(d);
		System.out.println(c);
		System.out.println(bl);
		System.out.println(st);
	}
}