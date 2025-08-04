package single;
import java.util.*;

public class Main {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		List<String> l = new ArrayList<String>(Arrays.asList("Bro","Fdz"));
		l.add("Bro");
		l.add("Hi");
		l.add("buddy");
		
		
		//This is used for filtering the things in the java
		l.stream().
		filter(s -> ((String) s).startsWith("H"))
		.forEach(System.out::println);
		
		//This is the thing that can make the array to convert to lower case here
		l.stream()
		.map(s -> ((String) s).toUpperCase())
		.forEach(System.out::println);
		
		l.stream()
		.map(String::toLowerCase)
		.forEach(System.out::println);
		
		//This is used to sort the methods here
		l.stream()
		.sorted()
		.forEach(System.out::println);
		
		
	}

}
