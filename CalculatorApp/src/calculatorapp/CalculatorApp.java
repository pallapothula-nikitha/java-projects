package calculatorapp;

import java.util.*;

import elements.Elements;
public class CalculatorApp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Elements e = new Elements(20, 10);
		System.out.println("Addition: " + e.addition());
		System.out.println("Subtraction: " + e.subtraction());
		System.out.println("Multiplication: " + e.multiplication());
		e.divide();
		Elements e1 = new Elements(23, 0);
		e1.divide();
		int i = sc.nextInt();
		int j = sc.nextInt();
		Elements e2 = new Elements(i, j);
		System.out.println("Addition: " + e2.addition());
		System.out.println("Subtraction: " + e2.subtraction());
		System.out.println("Multiplication: " + e2.multiplication());
		e2.divide();
		sc.close();
	}
	
}
