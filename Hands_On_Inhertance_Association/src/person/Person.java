package person;

public class Person {
	protected String fname;
	
	protected String lname;
	protected Address address;
	public Person(String f, String l, Address a) {
		fname = f;
		lname = l;
		address = a;
	}
	public String getFname() {
		return fname;
	}
	public void setFname(String fname) {
		this.fname = fname;
	}
	public String getName() {
		return fname +" " + lname;
	}
	 public void getPerson() {}
	
}
