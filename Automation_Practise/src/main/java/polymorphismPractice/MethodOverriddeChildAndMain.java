package polymorphismPractice;

public class MethodOverriddeChildAndMain extends MethodOverriddeParent{

	public static void main(String[] args) {
		
		MethodOverriddeChildAndMain m = new MethodOverriddeChildAndMain();
		m.methodOverriddeExm1();
		m.methodOverriddeExm2();
		m.methodoverrideChildClassOwnMethod();
		m.thisAndSuperkeywordUsage();

	}
	
	
	String colour = "White";
	public void thisAndSuperkeyword() {
		System.out.println("I am from child class method for this exm");
		
	}
	public void thisAndSuperkeywordUsage() {
		System.out.println("---------------------------------");
		this.thisAndSuperkeyword();
		System.out.println("Coulour variable from child: " + this.colour);
		System.out.println("---------------------------------");
		System.out.println("Coulour variable from parent: " + super.colour);
		super.superKeywardExm();
		System.out.println("---------------------------------");
	}
	
	
	public void methodoverrideChildClassOwnMethod() {
		System.out.println("I am methodoverrideChildClassOwnMethod");
	}
	
	
	public void methodOverriddeExm1() {
		System.out.println("I am methodOverriddeExm1");
	}
	
	public void methodOverriddeExm2() {
		System.out.println("I am methodOverriddeExm2");
	}

}
