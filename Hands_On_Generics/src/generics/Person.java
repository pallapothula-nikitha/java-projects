package generics;

public class Person {
	protected String name;
	protected int age;
	public Person(String n, int a) {
		name=n;
		age=a;
	}
	
	public String getName() {
		return name;
	}
	public int getAge() {
		return age;
	}
	public String toString() {
		
		return name +" "+ age+" ";
		
	}

}
