package encapsulation;

public class EncapsulationMain {

	public static void main(String[] args) {
		
		Encapsulation ec = new Encapsulation();
		
		ec.setAccHolderName("Satveek Islam");
		ec.setAccNumber(109987656);
		ec.setPinNumber(2019);
		ec.setAmt(2000.110);
		
		
		System.out.println(ec.getAccHolderName());
		System.out.println(ec.getAccNumber());
		System.out.println(ec.getPinNumber());
		System.out.println(ec.getAmt());
		
	}

}
