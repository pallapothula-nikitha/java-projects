package abstractclass;

import food.*;
public class ClassName {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Food[] f = new Food[10];
		f[0] = new Apple("Apple","Red");
		f[1] = new Apple("Apple","Green");
		f[2] = new Papaya("Papaya","Sweet");
		f[3] = new Papaya("Papaya","Sour");
//		for(int i=0;i<f.length;i++) {
//			if(f[i]!=null) {
//				f[i].displayName();
//				f[i].displayExtra();
//				f[i].procedureToServe();
//				
//			}
//		}
//		
		f[2].displayName();
		
		Papaya p = new Papaya("Buddy", "Good");
		p.displayName();

	}

}
