package encapsulationDemo;

// Declares the public class Encapsulation. This class represents an object 
// (like a bank card or account) whose internal data needs to be protected.
public class Encapsulation {
	
	// ----------------------------------------------------------------------------------
	// CONCEPT SUMMARY: ENCAPSULATION
	// 
	// Encapsulation is the mechanism of wrapping the data (variables) and the code 
	// acting on the data (methods) together as a single unit.
	// 
	// How it is achieved in Java:
	// 1. **Data Hiding**: Declaring the class variables as `private`.
	// 2. **Controlled Access**: Providing public **Getter** (read) and **Setter** (write) methods 
	//    to access and modify the private variables.
	// 
	// Benefits: Security (data cannot be directly accessed/modified) and Data Control 
	// (we can add validation logic inside the Setter methods).
	// ----------------------------------------------------------------------------------
	
	// Data Hiding: These are the private instance variables (data members).
	// By making them 'private', they are inaccessible directly from outside this class.
	private String cardHolderName;
	private int cardPinNo;
	private String cardNo;
	private String accNo;
	
	
	// --- Start of Public Getter and Setter Methods (The "Doors" to the Private Data) ---
	
	// GETTER for cardHolderName (Allows read-only access to the private variable)
	public String getCardHolderName() {
		return cardHolderName;
	}
	
	// SETTER for cardHolderName (Allows controlled write access to the private variable)
	public void setCardHolderName(String cardHolderName) {
		// 'this.cardHolderName' refers to the private instance variable
		// 'cardHolderName' refers to the local parameter passed into the method
		this.cardHolderName = cardHolderName; 
		// Validation/logic could be added here (e.g., if(cardHolderName != null) { ... })
	}
	
	// GETTER for cardPinNo
	public int getCardPinNo() {
		return cardPinNo;
	}
	
	// SETTER for cardPinNo
	public void setCardPinNo(int cardPinNo) {
		// The 'this' keyword is used to differentiate the instance variable from the local parameter.
		this.cardPinNo = cardPinNo;
	}
	
	// GETTER for cardNo
	public String getCardNo() {
		return cardNo;
	}
	
	// SETTER for cardNo
	public void setCardNo(String cardNo) {
		this.cardNo = cardNo;
	}
	
	// GETTER for accNo
	public String getAccNo() {
		return accNo;
	}
	
	// SETTER for accNo
	public void setAccNo(String accNo) {
		this.accNo = accNo;
	}
	
	// --- End of Public Getter and Setter Methods ---
}