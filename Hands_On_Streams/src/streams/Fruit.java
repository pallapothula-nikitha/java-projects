package streams;

public class Fruit {
	String name;
	public Fruit(String n) {
		name = n;
	}
	
	public String getFruit() {
		return name;
	}
	public String toString() {
		return "Fruit: " + name;
	}
}
