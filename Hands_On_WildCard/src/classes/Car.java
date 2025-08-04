package classes;

public class Car {
	private String name;
	private String model;
	public Car(String n, String m) {
		name = n;
		model = m;
	}
	public String toString() {
		return name + " " + model;
	}
}
