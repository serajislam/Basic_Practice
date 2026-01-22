package encapsulationPractice;

public class Encapsulation {
	public static void main(String[] args) {
		
		Encapsulation ec = new Encapsulation();
		
		ec.setCardHolderName("Satveek  Islam");
		ec.setAccNo("7436 5769 8199 0987");
		ec.setCardNo("8762 5467 4899 9980");
		ec.setPinNo(1987);
		
		System.out.println("Card holder name: " + ec.getCardHolderName());
		System.out.println("Account no: " + ec.getAccNo());
		System.out.println("Card no: " + ec.getCardNo());
		System.out.println("Pin no: " + ec.getPinNo());
		
	}
	
	
	
	private String cardHolderName;
	private String cardNo;
	private String accNo;
	private int pinNo;
	
	
	public String getCardHolderName() {
		return cardHolderName;
	}
	public void setCardHolderName(String cardHolderName) {
		this.cardHolderName = cardHolderName;
	}
	public String getCardNo() {
		return cardNo;
	}
	public void setCardNo(String cardNo) {
		this.cardNo = cardNo;
	}
	public String getAccNo() {
		return accNo;
	}
	public void setAccNo(String accNo) {
		this.accNo = accNo;
	}
	public int getPinNo() {
		return pinNo;
	}
	public void setPinNo(int pinNo) {
		this.pinNo = pinNo;
	}



	

}
