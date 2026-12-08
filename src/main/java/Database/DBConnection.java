package Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	

	public static Connection getConnection() throws SQLException{
		String userName = System.getenv("DB_USERNAME");
	    String password = System.getenv("DB_PASSWORD");
	    if (userName == null || password == null) {
	        throw new IllegalStateException(
	            "Database credentials are not configured"
	        );
	    }
		String url="jdbc:mysql://localhost:3307/student_management";
		return DriverManager.getConnection(url,userName,password);
	}
}
