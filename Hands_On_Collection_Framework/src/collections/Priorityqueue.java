package collections;
import java.util.*;
import classesss.*;
public class Priorityqueue {
	public static void main(String[] args) {
//		PriorityQueue<Fruit> p = new PriorityQueue();
//		p.add(new Fruit("Fjfn"));
//		p.add(new Fruit("vhsgs"));
//		p.add(new Fruit("jvsnbjv"));
//		while(!p.isEmpty()) {
//			System.out.println(p.poll());
//		}
		// Comparable is working for the Priority Queue but Comparator is not working for this one. in normal we need to use comrator in differnet way to sort the things
		//Comparator and Comparable are both working for the ArrayList
		List<Fruit> p = new ArrayList<>();
		p.add(new Fruit("Fjfn"));
		p.add(new Fruit("zjkdvhsgs"));
		p.add(new Fruit("jvsnbjv"));
		Collections.sort(p);
		for(Fruit t:p) {
			System.out.println(t);
		}
	}
}
