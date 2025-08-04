package collections;
import java.util.*;
import java.util.Map.*;

import classesss.*;

import java.util.Collection;
public class Hashmap {
	public static void main(String[] args) {
		HashMap<Fruit, Taste> h = new HashMap<>();
		h.put(new Fruit("Mango"), new Taste("Sour"));
		h.put(new Fruit("Orange"), new Taste("Sweet"));
		h.put(new Fruit("Papaya"), new Taste("Salty"));
		
//		for(int i=0;i<h.size();i++) {
//			System.out.println(h.getKey(i)+" "+h.getValue(i));
//		}
		Set<Fruit> key = h.keySet();
		for(Fruit k:key) {
			Taste t = h.get(k);
			System.out.println("Key: "+k+" "+"Value: "+t.getTaste());
		}
		// Integer iobj = Integer.valueOf(1); *AutoBoxing* // primitive types to the Wrapper classes
		//int i =iobj.intValue();  * Unboxing * //Wrapper classes to the primitive types
		

		Iterator<Map.Entry<Fruit, Taste>> iterator = h.entrySet().iterator();

		while (iterator.hasNext()) {
			Map.Entry<Fruit, Taste> entry = iterator.next();
			System.out.println("Fruit: " + entry.getKey() + ", Color: " + entry.getValue().getTaste());

		}
		
		for(Map.Entry<Fruit, Taste> t: h.entrySet()) {
			System.out.println("Fruit: " + t.getKey() + ", Color: " + t.getValue().getTaste());
		}
		Collection<Taste> t=h.values();
		for(Taste taste:t) {
			System.out.println(taste);
			System.out.println(taste.getTaste());
		}
	}
}
