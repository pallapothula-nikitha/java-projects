package single;
import java.util.function.*;

// Reference to static method
//class::staticMethod

public class StaticMethod {

	//Its taking the static method only see once
	public static void printMessage(String ms) {
		System.out.println(ms);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Print p = new Print();
		Consumer<String> pi = StaticMethod::printMessage;
		pi.accept("Its the static method refernce");

	}

}

//class::intanceMethod
// this is method reference type 3 clause
//class Print{
//	public  void printMessage() {
//		System.out.println("Its the instance method reference of a class" );
//	}
//}
//public class StaticMethod {
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		Print p = new Print();
//		Consumer<Print> pi = Print::printMessage;
//		pi.accept(p);
//
//	}
//
//}
