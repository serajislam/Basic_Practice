package methodAndConstructor;

public class Constructor {

	public static void main(String[] args) {

		// calling default constructor
		Constructor dCNS = new Constructor();
		dCNS.dConsValue();

		// calling parameterized constructor
		Constructor iCNS = new Constructor(100, 300);
		Constructor sCNS = new Constructor("Seraj", "Bina");
		iCNS.iConsValue();
		sCNS.sConsValue();

	}
	

	int a, b;
	String s, t;
	int addDef;
	int addintCons;

	// default constructor
	public Constructor() {
		a = 10;
		b = 20;
		addDef = a+b;
		
	}

	// parameterized constructor
	public Constructor(int c, int d) {
		a = c;
		b = d;
		addintCons = a+b;
	}

	// parameterized constructor
	public Constructor(String sName, String bName) {
		s = sName;
		t = bName;

	}

	// creating method to print default cons value
	public void dConsValue() {

		System.out.println("I am default cons value " + addDef);
		
	}

	// creating method to print  int param  cons value
	public void iConsValue() {

		System.out.println("I am int cons value " +addintCons);
		
	}
	
	// creating method to print  String param  cons value
		public void sConsValue() {

			System.out.println("I am String param cons value " + s + " " + t);
		}

}
