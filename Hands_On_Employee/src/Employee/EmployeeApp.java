package Employee;

public class EmployeeApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee e =new Employee();
		Employee.count();
		e.print();
		Employee e1 = new Employee("5642","Lisa",28);
		Employee.count();
		e1.print();
		Employee.getCount();

	}

}
