package demo;

import java.util.*;
import classes.*;
public class WildCardDemo {
	
	public static void print(List<?> list) {
		List li =new ArrayList();
		li.add(32);
		li.add(42);
		li.add(53.53);
		li.add(new Person("sdfs","scs"));
		list.addAll(li);
		for(Object l : list) {
			System.out.println(l.toString());
		}
		//list.add(new Person("fs","FSf"));
		
	}
//	public static void print(List<Person> list) {
//		for(Object l : list) {
//			System.out.println(l.toString());
//		}
//		list.add(new Person("fs","FSf"));
//		
//	}

	public static double sum(List<? extends Number> list) {//Upper Bounded WIldCard
		double s =0;
		for(Number l : list) {
			s += l.doubleValue();
		
		}
		//list.add(32);
		List li =new ArrayList();
		li.add(32);
		li.add(42);
		li.add(53.53);
		list.addAll(li); 	
		return s;
		
	}
	public static void printPerson(List<? extends Person> list) {
//		A list of collections (like List, Set, etc.)
//		Each collection contains elements that are either Person or subclasses of Person (like Employee).
		
//		The wildcard ? extends Person allows any subtype of Person.
//				So Collection<? extends Person> can be:
//				Collection<Person>
//				Collection<Employee>
//				Collection<Manager> (if Manager extends Person), etc.
		System.out.println("The list is for extends thing:");
		List li =new ArrayList();
		li.add(32);
		li.add(42);
		li.add(53.53);
		li.add(new Person("Fds","Fdszc"));
		li.add(new Student("dss","FSsd","Fsds"));
		list.addAll(li);
		for(Object p: list) {
			System.out.println(p.toString());
		}
		
		
	}
	
	public static void printList(List<? super Number> list) {//Lower Bounded WIldCard
		//double s =0;
		list.add(42);
		list.add(45.53);
		for(Object l : list) {
			//s += ((Number) l).doubleValue();
			System.out.println(l);
		
		}
		
		
	}
	public static void printStudent(List<? super Person> list) {//Lower Bounded WIldCard
		//You can add objects of type T (or its subclasses) to the collection.
		//You can only read objects as Object (not as T), because the exact type is unknown.
		System.out.println("The list is for super thing:");
		list.add(new Person("fs","Fds"));
		list.add(new Student("fd","fs","fdssf"));
		for(Object p: list) {
			System.out.println(p.toString());
		}
		
	}
	public static void main(String[] args) {
		ArrayList l =new ArrayList();
		l.add(new Person("Jod","vfds"));
		l.add(new Car("vdh","Grsc"));
		l.add(new Fruit("Mango"));
		Car c= new Car("Fx","Vfsx");
		l.add(c);
		//l.add(null);
		print(l);
		List nums= new ArrayList<>();
		nums.add(10);
		nums.add(453.543);
		nums.add(43.42f);
		System.out.println(sum(nums));
		printList(nums);
		
		List sl = new ArrayList();
		sl.add(new Student("first","last","5432345"));
		sl.add(new Person("gcxds","gdcxcv"));
		sl.add(new Car("Car","Grsc"));
		printPerson(sl); // here the sl is happening with the shallow copy
		printStudent(sl);
		System.out.println("With the help of deep copy:");//Its still happening with the shallow copy
		printStudent(new ArrayList<>(sl));
	}
}
