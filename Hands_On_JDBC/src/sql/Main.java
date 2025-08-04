package sql;
import java.util.*;
import java.sql.*;
class Main {
	public static void main(String[] args) {
		String url ="jdbc:postgresql://localhost:5432/shop";
		Connect connect= null;
		Statement stmt = null;
		ResultSet rs = null;
		Connection conn = null;
		Customers cs ;
		try {
			connect = new Connect(url,"postgres","1234");
			cs =  new Customers(connect);
			conn = connect.getConnect();
			stmt = conn.createStatement();
			List<Customer> cos = cs.getCustomers();
			for(Customer c:cos) {
				System.out.println(c);
			}
			
			Customer getById = cs.getCustomers(1);
			if(getById!=null) {
				System.out.println("It prints");
			}
			else {
				System.out.println("The id doent exist");
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		finally {
			try {
				if(rs!=null) rs.close();
				if(stmt!=null)stmt.close();
				if(conn!=null) conn.close();
			}catch(Exception e) {
				e.printStackTrace();
			}
		}
	}
}
