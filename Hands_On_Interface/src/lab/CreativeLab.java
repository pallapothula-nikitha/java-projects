package lab;

import arts.Creative;
public class CreativeLab {
	String name;
	public CreativeLab(String n) {
		name =n;
	}
	public void listCreators(Creative[] creators) {
		for(int i=0;i<creators.length;i++) {
			creators[i].print();
			creators[i].isArtist();
			creators[i].isCrafty();
			System.out.println();
		}
	}
}
