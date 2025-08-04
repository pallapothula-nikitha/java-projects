package app;
import java.util.*;
public class HangmanGame {
	private static int wrongAttempts;
	private static Thinker thinker;
	private static Guesser guesser;
	private static int MAX_ATTEMPTS;
	private static Set<Character> guessThinker;
	private static String hiddenString;
	public HangmanGame(Thinker t, Guesser g,int n) {
		thinker=t;
		guesser=g;
		MAX_ATTEMPTS =n;
		wrongAttempts=0;
		guessThinker=new HashSet<>();
	}
	public void start() {

		System.out.println("\nWelcome " + guesser.getName() + "! Try to guess the sentence set by " + thinker.getName());
		System.out.println("You have "+MAX_ATTEMPTS+" chance.");

		hiddenString= thinker.getSentance().toUpperCase();
		
		Scanner sc= new Scanner(System.in);
		displaySentence();
		while(wrongAttempts<MAX_ATTEMPTS) {
			System.out.println("Guess the Letter");
			displayHangman(wrongAttempts);
			char guess=Character.toUpperCase(sc.next().charAt(0));
			if(guessThinker.contains(guess)) {
				System.out.println("You have already guessed it");
				continue;
			}
			guessThinker.add(guess);
			if(hiddenString.indexOf(guess)==-1) {
				wrongAttempts++;
				System.out.println("You havent guessed correctly. You have "+(MAX_ATTEMPTS - wrongAttempts)+" chances.");
				continue;
				
			}
			if(isSentanceGuessed()) {
				System.out.println("You have guessed it write the Hidden Sentance is: "+ hiddenString);
				break;
			}
			displaySentence();
			
		}
		if(wrongAttempts ==  MAX_ATTEMPTS) {
			System.out.println("You are out of chance. The hidden sentence is: "+ hiddenString);
		}
		sc.close();
	}
	public static boolean isSentanceGuessed() {
		for(char c: hiddenString.toCharArray()) {
			if(c!=' '&&!guessThinker.contains(c)) {
				return false;
			}
		}
		return true;
		
	}
	public static void displaySentence() {
		StringBuilder display = new StringBuilder();
		for( char c: hiddenString.toCharArray()) {
			if(c==' ') {
				display.append(" ");
			}
			else if(guessThinker.contains(c)) {
				display.append(c);
			}
			else
				display.append("_");
			display.append(" ");
		}
		System.out.println("The Sentance is: "+display.toString().trim());
	}
	public static void displayHangman(int step) {
		String[] HangmanPosition= { """
	             _______
	            |/      
	            |       
	            |       
	            |       
	            |       
	            |___
	            """,
	            """
	             _______
	            |/      |
	            |       
	            |       
	            |       
	            |       
	            |___
	            """,
	            """
	             _______
	            |/      |
	            |      (_)
	            |       
	            |       
	            |       
	            |___
	            """,
	            """
	             _______
	            |/      |
	            |      (_)
	            |       |
	            |       
	            |       
	            |___
	            """,
	            """
	             _______
	            |/      |
	            |      (_)
	            |      \\|
	            |       
	            |       
	            |___
	            """,
	            """
	             _______
	            |/      |
	            |      (_)
	            |      \\|/
	            |       
	            |       
	            |___
	            """,
	            """
	             _______
	            |/      |
	            |      (_)
	            |      \\|/
	            |       |
	            |       
	            |___
	            """,
	            """
	             _______
	            |/      |
	            |      (_)
	            |      \\|/
	            |       |
	            |      / 
	            |___
	            """,
	            """
	             _______
	            |/      |
	            |      (_)
	            |      \\|/
	            |       |
	            |      / \\
	            |___
	            """,
	            """
	             _______
	            |/      |
	            |      (_)
	            |     _\\|/_
	            |       |
	            |      / \\
	            |___
	            """,
	            """
	             _______
	            |/      |
	            |      (x)
	            |     _\\|/_
	            |       |
	            |      / \\
	            |___
	            """
				
		};
		System.out.println(HangmanPosition[step]);
	}
}
