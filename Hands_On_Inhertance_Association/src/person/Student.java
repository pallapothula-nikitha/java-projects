package person;

public class Student extends Person{
	private String classStandard;
	public Student(String f, String l, Address a, String c) {
		super(f, l, a);
		classStandard = c;
	}
	public void getPerson() {
		System.out.println("The name is: " + super.getName());
		this.address.getAddress();
		System.out.println("The class name is: " + classStandard);
	}
	
}
