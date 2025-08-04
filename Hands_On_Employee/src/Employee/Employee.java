package Employee;

public class Employee {
	static int emplyee =0;
	String id;
	String name;
	int age;
	public Employee() {
		id="1234";
		name="Pandu";
		age=20;
	}
	public Employee(String i, String n,int a) {
		id=i;
		name=n;
		age=a;
	}
	public static void count() {
		emplyee++;
	}
	public static void getCount() {
		System.out.println(emplyee);
	}
	public void print() {
		System.out.println("EMployee Id: "+ id);
		System.out.println("Employee Name: "+ name);
		System.out.println("Employee Age: "+age);
		
	}

}
