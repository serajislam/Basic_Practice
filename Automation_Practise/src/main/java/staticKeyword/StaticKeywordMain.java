package staticKeyword;

public class StaticKeywordMain extends StaticKeyword{

	public static void main(String[] args) {
		
		
		//static method can be access directly wothout creating object using extends(inherotance) keyword
		//staticMethod();
		//System.out.println("I am static variable" + sti);
		
		
		//non static method can not be access directly wothout creating object
		//creating object to access non static method and variable
		StaticKeyword sk = new StaticKeyword();
		//sk.nonStaticMethod();
		//System.out.println("I am non static variable" + sk.nonsi);
		
		
		//static and non static stuff can be access directly into non static method
		// call in main method though object only
		sk.accessNonstaticAndStatic();

	}

}
