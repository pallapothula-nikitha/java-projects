package classes;

public class Student extends Person{
	private String rollNo;
	public Student(String f, String l, String r) {
		super(f, l);
		rollNo = r;
	}
	public String toString() {
		return fname +" " + lname + " " + rollNo;
	}
}
