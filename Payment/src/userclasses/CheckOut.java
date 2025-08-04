package userclasses;
import interfaces.Payment;
public class CheckOut {
	public String name;
	public CheckOut(String n) {
		name = n;
	}
	public void listCheckOut(Payment p) {
		
			System.out.println(p.processPayment(10000.0));
			p.printDetails();
		
	}
}
