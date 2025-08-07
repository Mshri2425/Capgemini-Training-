package Bankingg;

import Banking.dao.AccountDAO;
import Banking.dao.AccountDAOImpl;
import Banking.model.Account;


public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AccountDAO dao = new AccountDAOImpl();
		dao.createdAccount(new Account(101, "Ramesh", 5000));
		dao.createdAccount(new Account(201, "Sumesh", 5000));
		
		dao.transferFunds(101,  201, 750);
		
		System.out.println(dao.getAccount(101));
		System.out.println(dao.getAccount(201));

	}

}
