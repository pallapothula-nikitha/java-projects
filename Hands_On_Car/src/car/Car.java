package car;

public class Car {
	private String name;
	private String model;
	private String engineType;
	private int fuel;
	private int manufacturingYear;
	private String status;
	public Car(String n, String m,String e, int f, int y) {
		name = n;
		model = m;
		engineType = e;
		fuel = f;
		manufacturingYear = y;
	}
	public void addFuel(int f) {
		fuel += f;
	}
	public void start() {
		status = "Car has Started";
	}
	public void stop() {
		status = "Car has Stopped";
	}
	public void current() {
		System.out.println("The status of the Car is: " + status);
	}
	public void displayDetails() {
		System.out.println("The Name of the Car: "+ name);
		System.out.println("The Model of the Car: "+ model);
		System.out.println("The Engine Type of the Car: "+ engineType);
		System.out.println("The Fuel present in the Car: "+ fuel);
		System.out.println("The Manufacturing Year of the Car: "+ manufacturingYear);
		System.out.println("The Status of the Car: "+ status);
		System.out.println();
	}

}
