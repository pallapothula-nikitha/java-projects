package sql;
import java.sql.*;
//This one is used for the tables only 
public class PrepaStmt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String url ="jdbc:postgresql://localhost:5432/shop";
		//Connect connect= null;
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		try {
			conn = DriverManager.getConnection(url,"postgres","1234");
			String sql = "select * from app.customers where cost_id = ?";
			stmt = conn.prepareStatement(sql);
			stmt.setInt(1,5);
			rs = stmt.executeQuery();
			while(rs.next()) {
				System.out.println(rs.getInt(1) + " " + rs.getString(2)+" " + rs.getString(3)+" "+rs.getString(4));
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		finally {
			try {
			if(rs!=null) rs.close();
			if(stmt!=null) stmt.close();
			if(conn!=null) conn.close();
			}catch(Exception e) {
				e.printStackTrace();
			}
		}

	}

}
