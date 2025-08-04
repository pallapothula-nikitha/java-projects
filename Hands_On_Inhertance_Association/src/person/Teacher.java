package person;

public class Teacher extends Person {
	private String subject;
	public Teacher(String f, String l,Address a, String s) {
		super(f, l, a);
		subject = s;
	}
	public String getSubject() {
		return subject;
	}
	public void getPerson() {
		System.out.println("The name is: "+ super.getName());
		this.address.getAddress();
		System.out.println("The Subject is: " + this.getSubject());
	}
}
