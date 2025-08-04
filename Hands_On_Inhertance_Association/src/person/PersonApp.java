package person;

public class PersonApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Address a = new Address("Main Bazzar", " Chagalamari", "Kurnool");
		Person p = new Person("Lucy", " Kamel", a);
		Student s = new Student("Lucky ", "Koushal", new Address("Kanakala","Proddutur","Kadapa"),"11th Grade");
		Teacher t = new Teacher("Shraddha", "Kapoor", a, "Arts");
		t.getPerson();
		s.getPerson();
		a.getAddress();
		//System.out.println(p.getAddress());
		p.address.getAddress();
		s.address.getAddress();
		Person ps = new Student("Duffer", "Lucy", new Address("kjdus","fshj","shgs"),"7th");
		Person pt = new Teacher("Pinky","Oberai", new Address("Kanaka","Mumbai","Maharastra"),"Enterntainment");
		Person[] personOnTour = new Person[2];
		personOnTour[0] = ps;
		personOnTour[1] = pt;
		int i = 0;
		for(;i<personOnTour.length;) {
			if(personOnTour[i]!=null)
				personOnTour[i].getPerson();
			i++;
		}
		

	}

}
