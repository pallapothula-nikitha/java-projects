package car;

public class CarApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car c = new Car("Maruti Suzuki", " Topend", "Diesel", 3000, 2014);
		c.start();
		c.current();
		c.displayDetails();
		c.addFuel(10000);
		c.stop();
		c.displayDetails();

	}

}
