package sql;

public class Customer {
	int id;
	String name;
	String email;
	String city;
	public Customer(int i, String n,String e,String c) {
		id=i;
		name=n;
		email=e;
		city=c;
	}
	
	public String toString() {
		return id+" "+name+" "+email+" "+city;
	}
}
