package classes;
import interfaces.Animal;

public class Dog implements Animal{
	private String dogTalk;
	public void setTalk(String t) {
		dogTalk = t;
	}
	public void makeSound() {
		System.out.println("It makes Bark Sound");
	}
	public String getTalk() {
		return dogTalk;
	}
}
