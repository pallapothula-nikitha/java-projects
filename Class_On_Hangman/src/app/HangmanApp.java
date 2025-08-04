package app;
import java.util.*;
public class HangmanApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter Thinker the name:");
		Thinker thinker = new Thinker(sc.nextLine());
		System.out.println("Enter the sentence: ");
		thinker.setSentance(sc.nextLine());
		
		System.out.println("Enter the Guesser name:");
		Guesser guesser = new Guesser(sc.nextLine());
		HangmanGame game= new HangmanGame(thinker, guesser, 10);
		game.start();
		sc.close();
	}

}
