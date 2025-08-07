package Banking.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DBConnection {

	private static final String URL = "jdbc:mysql://localhost:3306/bankdb";
	private static final String UNM = "root";
	private static final String PWD = "Mshri@2425";
	
	private static Connection conn = null;
	public static Connection getConnection() {
		if(conn==null) {
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				conn=DriverManager.getConnection(URL, UNM, PWD);
			}
			catch(ClassNotFoundException c) {
				c.printStackTrace();
			}
			catch(SQLException s) {
				s.printStackTrace();
			}
		}
		return conn;
	}

}