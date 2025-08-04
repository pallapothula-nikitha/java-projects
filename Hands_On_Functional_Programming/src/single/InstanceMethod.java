package single;

import java.util.function.Supplier;

//Reference to instance method of a particular object
//instance::instanceMEthod
public class InstanceMethod {
	//It is not a static method observe once
	public String getGreetings() {
		return "Hello i am instance";
	}
	
	public static void main(String[] args) {
		InstanceMethod obj = new InstanceMethod();
		
		Supplier<String> s= obj::getGreetings;
		
		System.out.println(s.get());
	}

}
