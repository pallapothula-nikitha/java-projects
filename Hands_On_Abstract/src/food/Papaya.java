package food;

public class Papaya extends Food{
	private String taste;
	public Papaya(String n, String t) {
		super(n);
		taste = t;
	}
	public void procedureToServe() {
		System.out.println("Clean it\n Cut it\n Remove seeds \n Eat it\n");
	}
	public void displayExtra() {
		System.out.println("The taste is: "+ taste);
	}
//	public void displayName() {
//		System.out.println("The name of the fruit is: "+ taste);
//	}
	
}
