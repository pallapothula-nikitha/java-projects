package collections;
import java.util.*;

import classesss.Fruit;
public class ArrayLis {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vector<Fruit> f =  new Vector();
		System.out.print(f.capacity());
		f.add(new Fruit("Mango"));
		f.add(new Fruit("Papaya"));
		f.add(new Fruit("Guava"));
		f.add(new Fruit("Papaya"));
		f.add(new Fruit("Guava"));
		f.add(new Fruit("Papaya"));
		f.add(new Fruit("Guava"));
		f.add(new Fruit("Papaya"));
		f.add(new Fruit("Guava"));
		System.out.println("Size: " + f.size()); 
		System.out.print(f.capacity());
		for(int i=0;i<f.size();i++) {
			System.out.println(f.get(i).toString());
		}
		
		System.out.println("The for each loop: ");
		for(Fruit fr : f) {
			System.out.println(fr.toString());
		}
		
		Iterator<Fruit> it = f.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
	}

}


