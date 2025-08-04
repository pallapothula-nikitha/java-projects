package sql;

import java.sql.*;
public class CallFunction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url ="jdbc:postgresql://localhost:5432/shop";
		Connection conn= null;
		CallableStatement cs = null;
		ResultSet rs = null;
		try {
			conn = DriverManager.getConnection(url,"postgres","1234");
			cs = conn.prepareCall("{ ? = call get_discount(68) }");
			cs.registerOutParameter(1, Types.NUMERIC); // Return
			//cs.setDouble(2, 100);
			 cs.execute();
			 double res = cs.getDouble(1);
			 System.out.println(res );
//			while(rs.next()) {
//				System.out.println(rs.getString(1) + " " + rs.getDouble(2));
//			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		finally {
			try {
				if(rs!=null) rs.close();
				if(cs!=null) cs.close();
				if(conn!=null) conn.close();
			}catch(Exception e) {
				e.printStackTrace();
			}
		}
	}

}
