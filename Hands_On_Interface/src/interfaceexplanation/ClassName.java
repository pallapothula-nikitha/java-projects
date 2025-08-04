package interfaceexplanation;

import arts.Creative;
import arts.Sportive;
import lab.CreativeLab;
import lab.SportsLab;
public class ClassName {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Creative[] creators = new Creative[2];
		Student s = new Student("Lucy","Walka","8th sem");
		s.setSkillCrafting(Creative.SKILL_CRAFTING);
		s.setSkillPainting(Creative.SKILL_PAINTING);
		creators[0] = s;
		creators[1] = new Student("Buddy","Kjdu","65th sem");
		//s.setSkillCrafting(Creative.SKILL_CRAFTING)
		CreativeLab cl = new CreativeLab("Creative lab");
		cl.listCreators(creators);
		
		Sportive[] sports = new Sportive[2];
		Student s1 = new Student("Pandu","Kaidhi","43th sem");
		s1.setGameName(Sportive.GAME_NAME);
		sports[0] = s1;
		sports[1] = new Student("Pnsjb","vdshj","47bfsjb");
		
		SportsLab sl = new SportsLab("Sports name");
		sl.listSportive(sports);

	}

}
