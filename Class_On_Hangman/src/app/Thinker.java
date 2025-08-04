package app;

public class Thinker {
	private final String name;
	private String hiddenString;
	public Thinker(String n) {
		name=n;
	}
	public void setSentance(String s) {
		hiddenString = s;
	}
	public String getSentance() {
		return hiddenString;
	}
	public String getName() {
		return name;
	}

}
