package employee;

public class Department {
	private String name;
	private Employee[] e = new Employee[20];
	static int count = 0;
	public Department(String n,Employee e) {
		name = n;
		this.e[count] = e;
		count++;
	}

	public Employee getE(int c) {
		return e[c];
	}
	
	public void displayDepartment() {
		System.out.println(name);
	}
	
	public void display(int c) {
		System.out.println(name);
		this.e[c].displayDetails();
		
	}
	
	
	
	
}
