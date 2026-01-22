package encapsulationDemo;

// The main class containing the entry point of the program.
public class EncapsulationMain {

	// The main method where program execution begins.
	public static void main(String[] args) {
		
		// Creates a new object (instance) of the Encapsulation class.
		Encapsulation ec = new Encapsulation();
		
		// WRITE/SET DATA: Using public Setter methods to modify the private variables.
		// This is the only way to set the values from outside the Encapsulation class.
		ec.setCardHolderName("Satveek Islam");
		ec.setAccNo("1234567809876543");
		ec.setCardNo("66109834521098762");
		ec.setCardPinNo(1098);
		
		// READ/GET DATA: Using public Getter methods to retrieve the private variables' values.
		// This is the only way to read the values from outside the Encapsulation class.
		
		// Calls the Getter method and prints the Card Holder Name.
		System.out.println(ec.getCardHolderName()); // Output: Satveek Islam
		
		// Calls the Getter method and prints the Account Number.
		System.out.println(ec.getAccNo()); // Output: 1234567809876543
		
		// Calls the Getter method and prints the Card Number.
		System.out.println(ec.getCardNo()); // Output: 66109834521098762
		
		// Calls the Getter method and prints the Card PIN Number.
		System.out.println(ec.getCardPinNo()); // Output: 1098
		
	}

}