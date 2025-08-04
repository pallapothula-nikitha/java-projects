package person;

public class Employee extends Person {
	private double salary;
	public Employee(String name, int age, double s) {
		super(name,age);
		salary=s;
	}
	public double getSalary() {
		return salary;
	}
}
