package encapsulationPractice;

public class Encapsulation {
	
	private String cardHolderName = "";
	private String accNumber = "";
	private String cardNumber = "";
	private int pinNo ;
	
	
	public void setCardHolderName(String cardHolderName) {
		this.cardHolderName = cardHolderName;
	}
	
	public void setAccNumber(String accNumber) {
		this.accNumber = accNumber;
	}
	
	public void setCardNumber(String cardNumber) {
		this.cardNumber = cardNumber;
	}
	
	public void setPinNo(int pinNo) {
		this.pinNo = pinNo;
	}
	
	
	
	public String getCardHolderName() {
		return cardHolderName;
	}
	public String getAccNumber() {
		return accNumber;
	}
	
	
	
	public String getCardNumber() {
		return cardNumber;
	}
	
	public int getPinNo() {
		return pinNo;
	}
	
	

}
