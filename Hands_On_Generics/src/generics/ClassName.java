package generics;
import java.util.*;
public class ClassName {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Integer a[] = { 12,42,52};
		Rectangle r = new Rectangle(12, 12, a);
		System.out.println(r.getArea());
		r.getArray();
		Float f[] = {53.53f,432.5f,42.4f};
		Rectangle r1 = new Rectangle(53.4,55.23,f);
		System.out.println(r1.getArea());
		r1.getArray();
		
		Generics g = new Generics(new Employee("Lucy",123,90353));
		System.out.println(g.getName());
		
		Generics g1 = new Generics(new Person("Lucy",123));
		System.out.println(g1.getName());
		
		List<Employee> gl = new ArrayList<>();
		gl.add((new Employee("BUdy",64,53465)));


		
		List<Integer> nums = Arrays.asList(1,2,3);
		List<String> strings = Arrays.asList("apple","orange");
		List<Integer> e2 = new ArrayList<>(nums);
		List<String> e3 = new ArrayList<>(strings);
		
		List<Employee> e = new ArrayList<>();
		e.add(new Employee("Cdj",43,422341));
		//e.add(new Person("rsfcds",42));
		
		List<Collection<? extends Person> >p = new ArrayList<>();
		p.add(Arrays.asList(new Person("Hi",53),new Person("Luyc",64)));
		p.add(Arrays.asList(new Employee("Ni",32,43422),new Employee("jgdh",43,5353)));
		//p.add(new Person("Fvs",43));
		
		print(gl);
		print(e);
		printPerson(p);
		

	}
	public static <T> void print(List<T> a) {
		for(T ele : a) {
			System.out.println(((Person) ele).toString());
		}
	}
	public static void printPerson(List<? extends Collection<? extends Person>> a) {
	    for (Collection<? extends Person> group : a) {
	        for (Person person : group) {
	            System.out.println(person);
	        }
	    }
	}


}
