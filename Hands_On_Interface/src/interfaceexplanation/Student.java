package interfaceexplanation;

import arts.Creative;
import arts.Sportive;

public class Student extends Person implements Creative, Sportive{
	private String sem;
	private String skillPainting ;
	private String skillCrafting;
	private String gameName;
	public Student(String f, String l, String s) {
		super(f,l);
		sem =s;
	}
	public void setSkillPainting(String p) {
		skillPainting = p;
	}
	public void setSkillCrafting(String p) {
		skillCrafting = p;
	}
	@Override
	public void print() {
		super.printName();
		System.out.println("The semecster is: "+ sem);
	}
	@Override
	public void isCrafty() {
		System.out.println("The craft is: "+skillCrafting);
		
	}
	@Override
	public void isArtist() {
		System.out.println("The skill is: "+skillPainting);
	}
	public void setGameName(String g) {
		gameName = g;
	}
	@Override
	public String getGameName() {
		return gameName;
	}
	
	
}
