package interfaces;

public interface Animal {
	public static final String DOG_TALK="Bark";
	public static final String CAT_TALK="Meow";
	public static final String DUCK_TALK ="Buck";
	public void makeSound();
	public String getTalk();
	public void setTalk(String t);
}
