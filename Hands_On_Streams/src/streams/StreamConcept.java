package streams;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;
public class StreamConcept {

	@SuppressWarnings("unchecked")
	public static void main(String[] args) {
		List<String> list = Arrays.asList("BJvusks","fs","swf","swf","hfd","fdscd");
		Stream<String> s = list.stream();
		
		Integer i = Stream.of(2,4,5,42,4)
				.reduce(0,Integer::sum);
		System.out.println(i);
		
		
		List<String> r=list.stream()
				.filter(n -> n.length() >5)
				.collect(Collectors.toList());
		r.stream().forEach(System.out::println);
		
		
		list.stream()
		.map(str -> ((String) str).startsWith("f"))
		.forEach(System.out::println);
		
		
		list.stream()
		.map(str -> ((String) str).toUpperCase())
		.forEach(System.out::println);
		
		
		list.stream()
		.sorted()
		.forEach(System.out::println);
		
		
		long count = list.stream()
				.filter(str -> str.contains("B"))
				.count(); //Its count the no of things that has be here
		
		
		list.stream()
		.distinct() // It will print unique elements
		.forEach(System.out::println);
		
		
		list.stream()
		.skip(1) //First object has been skipped
		.limit(2) // Second object has been 
		.forEach(System.out::println);
		
		
		Map<Integer,List<String>> group = list.stream()
				.collect(Collectors.groupingBy(String::length));
		
		System.out.println(group);	



		Map<Integer, String> g = list.stream()
				.collect(Collectors.toMap(
						String::length,
						str -> str,
						(existing, replacement) -> replacement)); // handle duplicates and the replacement can make the things to remove existing and store the new one 
		// existing can make the changes in the 
		System.out.println("Map of length to string: " + g);

		
		List<List<String>> nested = Arrays.asList(Arrays.asList("fd","Fsd"),Arrays.asList("ds","dsas"));
		System.out.println(nested);
		
		
		List<String> flat = nested.stream().flatMap(Collection::stream).collect(Collectors.toList());
		flat.stream().forEach(System.out::println);
		
		
		Map<Integer,String> map= Stream.of("Apple","Orange")
				.collect(Collectors.toMap(  fruit ->fruit.length(),fruit ->fruit));
		System.out.println(map);
		
		
		Map<String, Integer> safeMap = Stream.of("Apple", "Orange", "Apple")
				.collect(Collectors.toMap(fruit ->fruit, fruit ->1 ,(count1,count2) -> count1+count2));
		System.out.println(safeMap);
		
		
		String join = Stream.of("a","b","c")
				.collect(Collectors.joining(","));
		System.out.println(join);
		
		
		//Adding prefix here
		String fancy = Stream.of("a","b","c")
				.collect(Collectors.joining(",","{","}"));
		System.out.println(fancy);
		
		Map<Boolean, List<Integer>> partitioned = Stream.of(1,2,3,4,5)
				.collect(Collectors.partitioningBy(n -> (n%2 == 0)));
		System.out.println(partitioned);
		
		long count1 = Stream.of(1,2,3,4,5,6,1)
				.collect(Collectors.counting());
		System.out.println(count1);
		
		//Here it is returing the things of count,sum,min,max,average and returning the things here
		IntSummaryStatistics stats = Stream.of(1,2,3,4,5)
				.collect(Collectors.summarizingInt(Integer::intValue));
		System.out.println(stats);
		
		Map<Integer, List<Character>> result = Stream.of("Mosquito","Bull","LJi","Owl","Hello")
				.collect(Collectors.groupingBy(String::length, Collectors.mapping(str -> str.charAt(0), Collectors.toList())));
		System.out.println(result);
		
		Map<String,List<Person>> peopleByCity = Stream.of(new Person("Hi","Kurnool","Ap"),new Person("Hini","Kurnool","Ap"), new Person("Ni","Chickbalapur","Karnataka"),new Person("Hmodi","Kurnool","Ap"))
				.collect(Collectors.groupingBy(Person::getCity));
		System.out.println(peopleByCity);
		
		Map<String,Map<String,List<Person>>> peopleByStateAndCity =Stream.of(new Person("Hi","Kurnool","Ap"), new Person("Ni","Chickbalapur","Karnataka"),new Person("Hidfz","Kadapa","Ap"),new Person("Hidfzasd","Kadapa","Ap"),new Person("Hivxd","Kurnool","Ap"))
				.collect(Collectors.groupingBy(Person::getState,Collectors.groupingBy(Person::getCity)));
		System.out.println(peopleByStateAndCity);
		
		List<Fruit> fruit = Stream.of(new Fruit("Apple"), new Fruit("Orange"), new Fruit("Grapes"))
				.collect(Collectors.toList());
		System.out.println(fruit);
		
		List<Fruit> f = new ArrayList<>();
		Fruit f1 = new Fruit("Ni");
		f.add(new Fruit("Hid")); //The distinct checking the address here so it shows the differnce between them
		f.add(new Fruit("Hid"));
		f.add(new Fruit("Hid4"));
		f.add(new Fruit("Hiddf"));
		f.add(new Fruit("Hidg"));
		f.add(new Fruit("Hids"));
		f.add(new Fruit("Hidfg"));
		f.add(f1);
		f.add(f1);
		
		f.stream()
		.distinct()
		.forEach(System.out::println);
		
		
		
	}
}
