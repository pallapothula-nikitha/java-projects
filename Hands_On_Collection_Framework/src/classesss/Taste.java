/*This one is for the Compaarable collections to sort for the priorityQueue*/

//package classesss;
//
//import java.util.Comparator;
//
//public class Taste implements Comparable<Taste> {
//	private String name;
//
//	public Taste(String t) {
//		name = t;
//	}
//
//	public String getTaste() {
//		return "Taste: " + name;
//	}
//
//	public int compareTo(Taste other) {
//		return this.name.compareTo(other.name);
//	}
//	
//	public String toString() {
//		return getTaste();
//	}
//
//}

//This one for the comparator method to use
package classesss;

public class Taste {
    private String name;

    public Taste(String t) {
        name = t;
    }

    public String getName() {
        return name;
    }

    public String getTaste() {
        return "Taste: " + name;
    }

    @Override
    public String toString() {
        return getTaste();
    }
}
