package single;

import java.util.*;



//Reference to instance method of a class
//className:: intsanceMethod
public class InstanceMethodClass {
	public static void main(String[] args) {
		
		List<String> l = new ArrayList<>();
		l.addAll(Arrays.asList("Hi","dea","fesf","fdrg"));
		l.stream()
		.forEach(String::toLowerCase); //3rd type of method reference
		
		l.stream()
		.map(s -> ((String) s).toUpperCase()) //this is an instance method which is not static toUpperCase is an instance method
		.forEach(s -> System.out.println(s));
				
		List<Integer> s = new ArrayList<>(Arrays.asList(33,32,13,854));
		
		int n= s.stream().reduce(0, Integer::sum);
		System.out.println("The sum is: " +n);
		
		
		List<Employee> e = Arrays.asList(new Employee("Nik",42),new Employee("Hi",53));
		e.stream()
		.forEach(Employee::print);
	}

}

class Employee{
	private String name;
	private int age;
	public Employee(String n, int a) {
		name = n;
		age = a;
	}
	public void print() {
		System.out.println(name + " " +age);
	}
}
