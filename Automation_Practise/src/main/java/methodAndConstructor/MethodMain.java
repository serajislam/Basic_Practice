package methodAndConstructor;

public class MethodMain {
	
	public static void main(String[] args) {
		
		Method mt = new Method();
		mt.noParamNoReturn();
		mt.paramNoReturn("Hello Param but no return type method");
		System.out.println(mt.paramReturn("Hello param & return type method"));
		System.out.println(mt.returnNoParam());
	}

}
