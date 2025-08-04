package files;
import java.util.*;
public class Switch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc =  new Scanner(System.in);
		String msg = sc.next();
		String r = switch(msg) {
			case "sunny"-> "good";
			case "weather" ->"Cool";
			default ->"daf";
		};
			System.out.println(r);
			sc.close();

	}

}
