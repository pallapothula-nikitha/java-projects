package mainclasses;

import interfaces.Payment;
import classes.*;
import userclasses.*;
import java.util.*;
public class ClassName {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		Payment[] p = new Payment[2];
		System.out.println("If you want to use Credit Card use 0: \nIf you want to use Pay Pal use 1:");
		int t = sc.nextInt();
		if(t == 0) {
			p[0] = new CreditCardPayment("47826862929","8754624872","364283998342",356276.34);
			System.out.println("The payment was done with Credit Card Payment");
		}
		else if(t == 1) {
			p[1] = new PayPalPayment("47826862929","nikki@gmail.com",356276.34);
			System.out.println("The payment was done with Pay Pal Payment");
		}
		
		CheckOut c = new CheckOut("Checks");
		c.listCheckOut(p[t]);
		sc.close();

	}

}
