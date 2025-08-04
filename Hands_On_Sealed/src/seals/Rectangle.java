package seals;

public final class Rectangle extends Shape {
	long h;
	long b;
	public Rectangle(long h,long b) {
		this.h=h;
		this.b=b;
	}
	public long getArea() {
		return h*b;
	}
}
