package Banking.dao;

import Banking.model.Account;


public interface AccountDAO {
	int acc_no;
	String account_holder;
	float balance;
	public Account() {
		
	}
	public Account(int acc_no, String account_holder, float balance) {
		this.acc_no = acc_no;
		this.account_holder = account_holder;
		this.balance = balance;
	}
	public int getAcc_no() {
		return acc_no;
	}
	public void setAcc_no(int acc_no) {
		this.acc_no = acc_no;
	}
	public String getAccount_holder() {
		return account_holder;
	}
	public void setAccount_holder(String account_holder) {
		this.account_holder = account_holder;
	}
	public float getBalance() {
		return balance;
	}
	public void setBalance(float balance) {
		this.balance = balance;
	}
	public String toString() {
		return "Account_Holder "+ account_holder + " Account No "+ acc_no+ " Balance "+ balance;
	}
}
