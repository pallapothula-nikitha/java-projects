package seals;

public class Main {
	static void describe(Shape s) {
		switch(s) {
		case Circle c -> System.out.println("The radius: "+ c.r);
		case Square sq -> System.out.println("The side: " + sq.s);
		case Rectangle r ->System.out.println("The sides are: "+ r.b +" "+r.h);
		}
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Shape sc = new Circle(53);
		System.out.println(sc.getArea());
		Shape sr = new Rectangle(53,42);
		System.out.println(sr.getArea());
		Shape ss = new Square(53);
		System.out.println(ss.getArea());
		Square sss = new ShapedSquare("dhi",53);
		System.out.println(sss.getArea());
		describe(sc);
		

	}

}
