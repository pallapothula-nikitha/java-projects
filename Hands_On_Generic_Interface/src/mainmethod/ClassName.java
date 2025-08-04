package mainmethod;
import classes.*;
import interfaces.*;
public class ClassName {
	public static  void main(String[] args) {
		Generic g = new Generic<>("Age",42);
		System.out.println(g.getKey()+ " " + g.value);
		Generic g1 = new Generic<>(34,"Rfs");
		System.out.println(g1.key+ " " + g1.getValue());
		Generic g2 = new Generic<>("Hi","Buddy");
		System.out.println(g2.key+ " " + g2.getValue());
		
	}
}
