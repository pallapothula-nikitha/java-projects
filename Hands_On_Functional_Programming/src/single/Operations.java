package single;

interface Calculate{
	int operate(int a, int b);
}
public class Operations {
	public static void main(String[] args) {
		Calculate add = (a,b) -> a+b;
		Calculate mul = (a,b) -> a*b;
		
		System.out.println(add.operate(42, 40) + mul.operate(3, 5));
	}
}
