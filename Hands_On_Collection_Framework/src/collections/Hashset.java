package collections;
import java.util.*;

import classesss.*;
public class Hashset {
	public static void main(String[] args) {
		Set<Taste> t = new TreeSet<>();
		t.add(new Taste("Sweet"));
		t.add(new Taste("Sour"));
		t.add(new Taste("Salty"));
		
		for(Taste taste: t) {
			System.out.println(taste.getTaste());
		}
		
	}
}
