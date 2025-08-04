package employee;

public class Employee {
	private String name;
	private int age;
	private double salary;
	public Employee(String n, int a, double s) {
		name = n;
		age = a;
		salary = s;
	}
	
	public void setName(String n) {
		name = n;
	}
	public String getName() {
		return name;
	}
	public void displayDetails() {
		System.out.println("The name: " + name);
		System.out.println("The age: " + age);
		System.out.println("The Salary: " + salary);
		System.out.println();
	}
	

}
