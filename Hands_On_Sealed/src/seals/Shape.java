package seals;

public sealed abstract class Shape permits Circle, Rectangle, Square {
	public abstract long getArea();
	
}
