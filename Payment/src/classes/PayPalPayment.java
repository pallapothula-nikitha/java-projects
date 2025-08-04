package classes;
import interfaces.Payment;
public class PayPalPayment implements Payment{
	private String accountNo;
	private String emailAccount;
	private double balance;
	public PayPalPayment(String a, String e, double b) {
		accountNo = a;
		emailAccount = e;
		balance = b;
	}
	public double processPayment(double p) {
		if(balance - p < 0)
			System.out.println("The money is less");
		else
			balance -= p;
		
		return balance;
	}
	
	public void printDetails() {
		System.out.println("The Account Number: " + accountNo);
		System.out.println("The Email Account: " + emailAccount);
		System.out.println("The balance is: " + balance);
	}
}
