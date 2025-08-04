package lab;

import arts.Sportive;

public class SportsLab {
	String name;
	public SportsLab(String n) {
		name = n;
	}
	
	public void listSportive(Sportive[] sports) {
		for(int i=0;i<sports.length;i++) {
			sports[i].print();
			System.out.println("THe game name is: "+sports[i].getGameName());
		}
	}

}
