package classes;
import interfaces.Animal;
public class Duck implements Animal{
	private String duckTalk;
	public void setTalk(String t) {
		duckTalk = t;
	}
	public void makeSound() {
		System.out.println("It makes Buck Sound");
	}
	public String getTalk() {
		return duckTalk;
	}
}
