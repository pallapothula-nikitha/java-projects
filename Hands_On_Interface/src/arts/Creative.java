package arts;

public interface Creative {
	//Interface can have constants (static final)
	// interface cannot have varaibles,constructor, doesnt have body to the methods.
	//interface have multiple inheritance
	//interface with differnet classses like student , dog, cat, teacher, aeroplane,
	//interface we are using access modifier as public only
	//interface is the b/w the 2 classes one which uses(CreativeLab) and implements(Student)
	public static final String 	SKILL_PAINTING ="Painting";
	public static final String 	SKILL_TEACHING ="Teaching";
	public static final String SKILL_CRAFTING ="Wood Craft";
	public void isArtist();
	public void isCrafty();
	public void print();
	//public void setSkillCrafting(String skillCrafting);
}
