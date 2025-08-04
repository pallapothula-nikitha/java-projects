package person;

public class Address {
	public String street;
	public String city;
	public String state;
	public Address(String str, String c, String sta) {
		street = str;
		city = c;
		state = sta;
	}
	public void getAddress() {
		System.out.println("The address is: " + street + " " + city + " " + state);
	}

}
