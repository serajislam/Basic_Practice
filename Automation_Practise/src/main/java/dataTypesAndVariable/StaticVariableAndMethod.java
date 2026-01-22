package dataTypesAndVariable;

public class StaticVariableAndMethod {

	

	// static variable 
	static short staticShort  = 15;
	static byte staticByte= 20;
	static int statiInt= 5;
	static float staticFloat =  (float) 40.90;
	static double staticDouble = 50.20;
	static char staticChar = 'A';
	static boolean staticBollean = true;
	static String staticString = "Hello";
	
	//static method 
	
	public  static void staticMethod()
	{
		short s  = 5;
		byte b= 10;
		int i = 15;
		float f = (float) 20.10;
		double d = 20.20;
		char c = 'A';
		boolean bl = true;
		String st = "Hello World";
		System.out.println(" I am short in static method (staticMethod) from StaticVariableAndMethod class = " + s);
		System.out.println(" I am byte in static method (staticMethod) from StaticVariableAndMethod class = " + b);
		System.out.println(" I am int in static method (staticMethod) from StaticVariableAndMethod class = " + i);
		System.out.println(" I am float in static method (staticMethod) from StaticVariableAndMethod class  = " + f);
		System.out.println(" I am double in static method (staticMethod) from StaticVariableAndMethod class = " + d);
		System.out.println(" I am char in static method (staticMethod) from StaticVariableAndMethod class = " + c);
		System.out.println(" I am boolean in static method (staticMethod) from StaticVariableAndMethod class = " + bl);
		System.out.println(" I am String in static method (staticMethod) from StaticVariableAndMethod class = " + st);
		
	}

	
}
