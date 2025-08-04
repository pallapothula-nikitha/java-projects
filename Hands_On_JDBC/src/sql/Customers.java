package sql;

import java.sql.*;
import java.util.*;
public class Customers {
	Connection conn;
	Statement stmt;
	ResultSet rs;
	Connect connect;

	public Customers(Connect c) {
		connect = c;
	}
	
	public ArrayList<Customer> getCustomers() {
		List<Customer> cos= new ArrayList<Customer>();
		try {
			conn = connect.getConnect();
			stmt = conn.createStatement();
			rs = stmt.executeQuery("select * from app.customers");
			
			while(rs.next()) {
				Customer cs = new Customer(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4));
				cos.add(cs);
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
		return (ArrayList<Customer>) cos;
	}
	
	public Customer getCustomers(int id) {
		
		try {
			conn = connect.getConnect();
			stmt = conn.createStatement();
			rs = stmt.executeQuery("select * from app.customers");
			
			while(rs.next()) {
				int n = rs.getInt(1);
				String name= rs.getString(2);
				String email = rs.getString(3);
				String city = rs.getString(4);
				Customer cs = new Customer(n,name,email,city);
				if(id == n)
					return cs;
				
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
		return null;
	}
	
}
