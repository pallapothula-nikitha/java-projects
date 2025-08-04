package generics;

public class Rectangle <T extends Number>{
	private T length;
	private T width;
	private T[] arr = (T[]) new Integer[3];
	public Rectangle(T l,T w, T[] n) {
		length = l;
		width = w;
		arr = n;
	}
	public void getArray() {
		for(T t: arr) {
			System.out.println(t);
		}
	}

	public double getArea() {
		return length.doubleValue() * width.doubleValue();
	}
	
//	public void getArea() {
//		System.out.println((int)length * (int)width);
//	}

}
