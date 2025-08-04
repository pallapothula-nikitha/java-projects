package food;

public class Apple extends Food{
	private String color;
	public Apple(String n, String c) {
		super(n);
		color = c;
	}
	public void displayName() {
		System.out.println("The name of the fruit is: "+ color);
	}
	
	public void procedureToServe() {
		System.out.println("Clean it\n Cut it\n");
		
	}
	public void displayExtra() {
		System.out.println("The color is: "+color);
	}
}
