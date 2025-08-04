package elements;

public class Elements {
	private int i;
	private int j;
	public Elements(int i, int j) {
		this.i = i;
		this.j = j;
	}
	public int addition() {
		return i + j;
	}
	public int subtraction() {
		return i - j;
	}
	public int multiplication() {
		return i * j;
	}
	public void divide() {
		try {
		System.out.println("Division:" + i / j);
		}
		catch(ArithmeticException e) {
			System.out.println(e+"\nError Ocuured by zero");
		}
		finally {
			System.out.println("It always print");
		}
	}

}
