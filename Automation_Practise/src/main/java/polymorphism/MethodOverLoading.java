package polymorphism;

public class MethodOverLoading {
	
	int a = 10;
	int b = 20;
	int add1 = a+b;
	
	public void add() {
		System.out.println(add1);
		
	}
	
	public void add( int c, int d) {
		System.out.println(c+d);
		
	}
	
	public void add(String fName, String lName) {
		System.out.println(fName + "" +" "+lName);
		
	}

}
