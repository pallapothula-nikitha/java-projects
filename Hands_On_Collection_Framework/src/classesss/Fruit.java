package classesss;


public class Fruit implements Comparable<Fruit>{
	private String name;
	public Fruit(String n) {
		name = n;
	}
	
	
	public String getName() {
		return "Fruit: " + name;
	}
	
	public int compareTo(Fruit other) {
		return this.name.compareTo(other.name);
	}
	
	public String toString() {
		return getName();
	}
	
}



