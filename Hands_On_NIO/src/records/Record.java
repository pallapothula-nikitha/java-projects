package records;
record Person(String n,int a) {

public String greet() {
	return "Hello, my name is " + n + " and I am " + a + " Years old";
	}

}

public class Record {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Person p = new Person("fsad",543);
		System.out.println(p.n());
		System.out.print(p);
		System.out.println(p.greet());
	}

}
