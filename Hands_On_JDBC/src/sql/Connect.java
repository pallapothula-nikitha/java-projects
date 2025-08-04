package sql;

import java.sql.*;
public class Connect {
	String url;
	String user;
	String password;
	Connection conn;
	public Connect(String u, String us, String p) {
		url = u;
		user = us;
		password = p;
	}
	public Connection getConnect() throws SQLException {
		conn = DriverManager.getConnection(url,user,password);
		return conn;
	}
	public  void close() {
		try {
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
}
