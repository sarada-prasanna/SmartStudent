package smartstudent;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {
	public static Connection getConnection() {
		Connection connection = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/smartstudent_db","root","root");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return connection;
	}
}
