package mainmethod;
import interfaces.*;
import classes.*;
public class ClassName {
	public static void main(String[] args) {
		Animal[] a = new Animal[3];
		a[0] = new Cat();
		a[0].makeSound();
		a[1] = new Dog();
		a[1].makeSound();
		a[2] = new Duck();
		a[2].makeSound();
		a[0].setTalk(Animal.CAT_TALK);
		a[1].setTalk(Animal.DOG_TALK);
		a[2].setTalk(Animal.DUCK_TALK);
//		System.out.println(c.getTalk());
//		System.out.println(d.getTalk());
		for(int i =0;i<3;i++) {
			talk(a[i]);
		}
//		talk(d);
//		talk(c);
//		talk(du);
	}
	public static void talk(Animal a) {
		System.out.println("The talk of the animal is: " + a.getTalk());
	}
}
