package seals;

public sealed class Square extends Shape permits ShapedSquare{
	long s;
	public Square(long s) {
		this.s=s;
	}
	public long getArea() {
		return s*s;
	}
}
