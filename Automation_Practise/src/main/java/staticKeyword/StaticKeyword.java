package staticKeyword;

public class StaticKeyword {
	
	static int sti = 10;
	int nonsi = 20;
	
	
	//static method can be access directly wothout creating object
	public static void staticMethod() {
		
		System.out.println("This is static method");
		
	}
	
	public void nonStaticMethod() {
		System.out.println("This is nonStaticMethod");
	}
	
	
	//static and non static stuff can be access directly into non static method
	// call in main method though object only
	public void accessNonstaticAndStatic() {
		System.out.println(sti);
		System.out.println(nonsi);
		staticMethod();
		nonStaticMethod();
		
	}
			

}
