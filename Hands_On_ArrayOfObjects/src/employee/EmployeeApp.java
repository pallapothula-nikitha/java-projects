package employee;
import java.util.*;
public class EmployeeApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee[] e = new Employee[3];
		e[0] = new Employee("Lucky", 25, 25000.0);
		e[1] = new Employee("Lucy", 30, 30000.0);
		e[2] = new Employee("Luy", 25, 35000.0);
		Scanner sc= new Scanner(System.in);
	
//		for(int i = 0;i<3;i++) {
//			String n= sc.next();
//			int a=sc.nextInt();
//			double s =sc.nextDouble();
//			e[i] = new Employee(n,a,s);
//		}
		
		e[0].setName("Pandu");
		System.out.println("For each loop:");
		for(Employee em : e) {
			em.displayDetails();
		}
		
		Department d = new Department("Ece", e[0]);
		d.getE(0).displayDetails();
		Department d1 = new Department("Buddy", new Employee("Bob",42,452442));
		d1.displayDepartment();
		d1.getE(1).displayDetails();
		
		Department d2 = new Department("CSE", new Employee(e[1].getName(),54,324221));
		d2.getE(2).displayDetails();
		d2.display(2);
		
		sc.close();

	}

}
