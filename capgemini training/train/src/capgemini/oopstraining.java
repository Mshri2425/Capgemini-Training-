package capgemini;

interface PaymentGateway{
	void processPayement(double amount);
	void validatePayment();
}

abstract class Bank implements PaymentGateway{
	String bankName;
	public Bank(String bankName) {
		this.bankName=bankName;
	}
	
	void BankName() {
		System.out.println("bank "+bankName);
	}
	
	public void validatePayment() {
		System.out.println("performing standard kyc and fraud check.");
	}
}

class HDFCBank extends Bank{
	public HDFCBank() {
		super("HDFC bank");
	}

	@Override
	public void processPayement(double amount) {
		// TODO Auto-generated method stub
		System.out.println("processing "+amount+" through HDFC netbanking");
	}
}

class ICICIBank extends Bank{
	public ICICIBank() {
		super("ICICI Bank");
	}

	@Override
	public void processPayement(double amount) {
		// TODO Auto-generated method stub
		System.out.println("processing "+amount+" through ICICI netbanking");
	}
}

public class oopstraining {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bank user1=new HDFCBank();
		user1.BankName();
		user1.validatePayment();
		user1.processPayement(5000);
		System.out.println();
		Bank user2=new ICICIBank();
		user2.BankName();
		user2.validatePayment();
		user2.processPayement(2000);

	}

}
