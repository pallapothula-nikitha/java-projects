package classes;
import interfaces.Payment;
public class CreditCardPayment implements Payment{
	private String accountNo;
	private String phoneNo;
	private String cardNo;
	private double balance;
	public CreditCardPayment(String a, String p,String c, double d) {
		accountNo = a;
		phoneNo = p;
		cardNo = c;
		balance = d;
	}
	public double processPayment(double p) {
			balance -= p;
		return balance;
	}
	public void printDetails() {
		System.out.println("The Account Details are: ");
		System.out.println("The Account Number is: " + accountNo);
		System.out.println("The Card Number is: "+cardNo);
		System.out.println("The Phone Number is: " + phoneNo);
		System.out.println("The Balance is: " + balance);
		
	}
}
