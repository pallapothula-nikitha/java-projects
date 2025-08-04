package streams;

public class Person {
	String name;
	String City;
	String State;
	Person(String n, String c, String s){
		name = n;
		City =c ;
		State = s;
	}
	
	public String getCity() {
		return City;
	}
	public String getState() {
		return State;
	}
	public String toString() {
		return name + " " + City + " " +State;
	}
}
