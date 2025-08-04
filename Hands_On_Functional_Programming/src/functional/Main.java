package functional;

class Greet implements Greetings{
	public void sayGreetings(String n) {
		System.out.println("Hi Bro, " + n);
	}

}

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Greetings g = new Greetings(){ //This is a another way for the  Anonymous Class
			public void sayGreetings(String n) {
				System.out.println("Hello "+ n);
			}
			
		};
		g.sayGreetings("Niki");
		g.sayGreetings("Njdknsk");
		
		Greetings name = (n) -> {
			System.out.println("Hello Buddy, " + n);
			}; // This is a another way for the lambda function
			//Greetings name = (n) -> System.out.println("Hello Buddy, " + n);
		name.sayGreetings("HJO");
		
		// This is another way of using anonymous  class object
		new Greetings() {
			public void sayGreetings(String n) {
				System.out.println("hi "+n);
			}
		}.sayGreetings("hhj");
		
		Greet t = new Greet();
		t.sayGreetings("Pandu"); // This is a another way for the method
	}

}


