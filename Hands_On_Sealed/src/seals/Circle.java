package seals;

public non-sealed class Circle extends Shape{
	long r;
	public Circle(long ra) {
		r=ra;
	}
	public long getArea() {
		return (long) (3.14 * r*r);
	}
}
