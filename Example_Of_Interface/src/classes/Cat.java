package classes;
import interfaces.Animal;
public class Cat implements Animal{
	private String catTalk;
	public void setTalk(String t) {
		catTalk = t;
	}
	public void makeSound() {
		System.out.println("It makes Meow Sound");
	}
	public String getTalk() {
		return catTalk;
	}

}
