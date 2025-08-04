package food;

public abstract class Food {
	protected String name;
	public Food(String name){
		this.name= name;
	}
	public abstract void procedureToServe();
	public abstract void displayExtra();
	public void displayName() {
		System.out.println("The name of the fruit is: "+ name);
	}
}
