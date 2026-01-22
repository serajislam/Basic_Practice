package dataTypesAndVariable;

public class DataAndVariable {

	public static void main(String[] args) {
		
		System.out.println("--------------------instance variable-----------------------------------");
		
		//instance variable
	    short s = 5;
		byte b= 10;
		int i = 15;
		float f = (float) 20.10;
		double d = 20.20;
		char c = 'A';
		boolean bl = true;
		
		String st = "Hello"; 
		
		System.out.println("I am short in instance variable. my value = " + s);
		System.out.println("I am byte in instance variable. my value = " + b);
		System.out.println("I am int in instance variable. my value = " + i);
		System.out.println("I am float in instance variable. my value  = " + f);
		System.out.println("I am double in instance variable. my value = " + d);
		System.out.println("I am char in instance variable. my value = " + c);
		System.out.println("I am boolean in instance variable. my value = " + bl);
		System.out.println("I am String in instance variable. my value = " + st);

		
		System.out.println("---------------------Local Variable----------------------------------");
		
		// caling localVariable  method by creating object of the class(DataAndVariable)
		DataAndVariable lc = new DataAndVariable();
		lc.localVariable();
		
		System.out.println("-------------------Stattic Variable------------------------------------");
		// calling static variable from another class(StaticVariableAndMethod)
		
		System.out.println(" I am short static variable from StaticVariableAndMethod class = " + StaticVariableAndMethod.staticShort);
		System.out.println(" I am byte static variable from StaticVariableAndMethod class = " + StaticVariableAndMethod.staticByte);
		System.out.println(" I am int static variable from StaticVariableAndMethod class = " + StaticVariableAndMethod.statiInt);
		System.out.println(" I am float static variable from StaticVariableAndMethod class  = " + StaticVariableAndMethod.staticFloat);
		System.out.println(" I am double static variable from StaticVariableAndMethod class = " + StaticVariableAndMethod.staticDouble);
		System.out.println(" I am char static variable from StaticVariableAndMethod class = " + StaticVariableAndMethod.staticChar);
		System.out.println(" I am boolean static variable from StaticVariableAndMethod class = " + StaticVariableAndMethod.staticBollean);
		System.out.println(" I am String static variable from StaticVariableAndMethod class = " + StaticVariableAndMethod.staticString);

		
		
		System.out.println("------------------------Static Method-------------------------------");
		
		// calling static method from another class(StaticVariableAndMethod)
		StaticVariableAndMethod.staticMethod();
		
		
		
		
				
		

	}
	
	//local variable(Variable inside the method. its has access to inside the method only)
	
	public void localVariable() {
		
		short s = 10;
		int i = 15;
		byte b = 20;
		float f = (float)25.50;
		double d = 30.99;
		char c = 'a';
		boolean bl = true;
		
		System.out.println("I am local variable short " + s);
		System.out.println("I am local variable int " + i);
		System.out.println("I am local variable byte " + b);
		System.out.println("I am local variable float " + f);
		System.out.println("I am local variable double " + d);
		System.out.println("I am local variable char " + c);
		System.out.println("I am local variable boolean " + bl);
		
		
		
	}

}
