package encapsulationPractice;

public class EncapsulationMain {

	public static void main(String[] args) {
		
		Encapsulation ec = new Encapsulation();
		
		ec.setCardHolderName("Satveek Islam");
		ec.setAccNumber("2345678901986723");
		ec.setCardNumber("34353637381091234");
		ec.setPinNo(1079);
		
		
		System.out.println(ec.getCardHolderName());
		System.out.println(ec.getAccNumber());
		System.out.println(ec.getCardNumber());
		System.out.println(ec.getPinNo());

	}

}
