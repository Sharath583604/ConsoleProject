package in.com.Bank;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionClass {

	static Connection giveConnection() throws SQLException {
		String url = "jdbc:mysql://localhost:3306";
		String user = "root";
		String pass = "root";
		Connection con = DriverManager.getConnection(url, user, pass);

		return con;

	}

}
