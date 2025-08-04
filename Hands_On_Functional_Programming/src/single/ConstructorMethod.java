package single;

import java.util.function.Supplier;


// the method reference of using constructor
// className::new
class Person{
	public Person() { 
		System.out.println("Person Created");
	}
}
public class ConstructorMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Supplier<Person> person = Person::new;
		person.get();   

	}

}
