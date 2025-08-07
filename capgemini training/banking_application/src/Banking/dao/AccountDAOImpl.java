package Banking.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


import Banking.model.Account;
import Banking.util.DBConnection;


public class AccountDAOImpl implements AccountDAO{

	private Connection conn;
	public AccountDAOImpl() {
		conn = DBConnection.getConnection();
	}

	@Override
	public void createdAccount(Account account) {
		// TODO Auto-generated method stub
		String sql="insert into accounts(acc_no, holder_name, balance) values(?, ?, ?)";
		try(PreparedStatement pst = conn.prepareStatement(sql)){
			pst.setInt(1,  account.getAcc_no());
			pst.setString(2,  account.getAccount_holder());
			pst.setFloat(3,  account.getBalance());
			
			pst.executeUpdate();
			System.out.println("Account created :"+account.getAcc_no());
		}
		catch(SQLException s) {
			s.printStackTrace();
		}
		
	}

	@Override
	public Account getAccount(int acc_no) {
		// TODO Auto-generated method stub
		String sql="select acc_no, holder_name, balance from accounts where acc_no = ?";
		try(PreparedStatement pst = conn.prepareStatement(sql)){
			pst.setInt(1,  acc_no);
			ResultSet rs = pst.executeQuery();
			if(rs.next()) {
				return new Account(rs.getInt("acc_no"), rs.getString("holder_name"), rs.getFloat("balance"));
			}
		}
		catch(SQLException s) {
			s.printStackTrace();
		}
		return null;
	}

	@Override
	public void transferFunds(int fromAcc, int toAcc, float amount) {
		// TODO Auto-generated method stub
		String withdrawSql = "update accounts set balance = balance - ? where acc_no = ?";
		String depositeSql = "update accounts set balance = balance + ? where acc_no = ?";
		try{
			conn.setAutoCommit(false);
			Account from = getAccount(fromAcc);
			if(from == null || from.getBalance() < amount) {
				throw new SQLException("insufficient balance or invalid account");
			}
			try(PreparedStatement pst = conn.prepareStatement(withdrawSql)){
				pst.setFloat(1,  amount);
				pst.setInt(2,  fromAcc);
				pst.executeUpdate();
			}
			try(PreparedStatement pst2 = conn.prepareStatement(depositeSql)){
				pst2.setFloat(1,  amount);
				pst2.setInt(2, toAcc);
				pst2.executeUpdate();
			}
			conn.commit();
			System.out.println("Transfer Successful from AC- "+ fromAcc +" and to AC-"+ toAcc);
		}
		catch(SQLException s) {
			try {
				conn.rollback();
				System.out.println("Transfer Failed Transcation Rolled back.");
			}
			catch(SQLException e) {
				e.printStackTrace();
			}
			s.printStackTrace();
		}
		finally {
			try {
				conn.setAutoCommit(true);
			}
			catch(SQLException s) {
				s.printStackTrace();
			}
		}
		
	}

}