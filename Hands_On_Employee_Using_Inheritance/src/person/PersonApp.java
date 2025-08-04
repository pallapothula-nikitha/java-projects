package person;

public class PersonApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Person p = new Person("Nikitha", 20);
		Employee e = new Employee("Leesa", 28, 200000.0);
		System.out.println(p.getName());
		System.out.println(e.getName());
		System.out.println(e.getAge());
		Person pu = new Employee("Lucky",53, 700000.0); //Up Casting 
		System.out.println(pu.getName());
		Employee ed=(Employee) pu; //Down Casting
		System.out.println(ed.getName());
		System.out.println(ed.getAge());

	}

}
