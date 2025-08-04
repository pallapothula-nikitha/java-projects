package interfaceexplanation;

public class Person {
	private String fname;
	private String lname;
	
	public Person(String f, String l) {
		fname = f;
		lname = l;
	}
	public void printName() {
		System.out.println("The name is: "+fname+" "+lname);
	}
}
