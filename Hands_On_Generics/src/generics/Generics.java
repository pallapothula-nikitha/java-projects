package generics;

public class Generics<T extends Person> {
	private T name;
	public Generics(T n) {
		name = n;
	}
	public T getName() {
		return name;
	}
	public void setName(T n) {
		name = n;
	}
}
