package classes;

public class Person {
	protected String fname;
	protected String lname;
	public Person(String f, String l) {
		fname = f;
		lname =l;
	}
	public String toString() {
		return fname + " " + lname;
	}
}
