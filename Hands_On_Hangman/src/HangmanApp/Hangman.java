package HangmanApp;
import java.util.*;
public class Hangman {
	private static int wrongAttempts = 0;
	private static final int MAX_ATTEMPTS = 10;
	private static String hiddenString = "NIKKITHA IS TOPPER";
	private static Set<Character> guessThinker = new HashSet<>();
	public static void main(String[] args) {
		System.out.println("Welcome to Hangman Game\nLets Start the Game!!");
		Scanner sc= new Scanner(System.in);
		char guess;
		displaySentence();
		
		while(wrongAttempts < MAX_ATTEMPTS) {
			displayHangman(wrongAttempts);
			System.out.println("Guess a Letter");
			guess = Character.toUpperCase(sc.next().charAt(0));
			if(guessThinker.contains(guess)) {
				System.out.println("You have already guessed it!");
				continue;
			}
			guessThinker.add(guess);
			if(hiddenString.indexOf(guess) == -1) {
				wrongAttempts++;
				System.out.println("You have guessed incorrect and you have "+ (MAX_ATTEMPTS-wrongAttempts )+ " chance!!");
				continue;
			}
			displaySentence();
			if(isSentenceGuessCorrect()) {
				System.out.println("You have Guessed it correct "+ hiddenString);
				break;
			}
			
			
		}
		if(wrongAttempts == MAX_ATTEMPTS) {
			System.out.println("Your chances has been completed. The sentence is: " + hiddenString);
			
		}
		sc.close();
		
	}
	public static boolean isSentenceGuessCorrect() {
		for(char c : hiddenString.toCharArray()) {
			if(c!=' ' && !guessThinker.contains(c)) {
				return false;
			}
		}
		return true;
		
	}
	public static void displaySentence() {
		StringBuilder display = new StringBuilder();
		for(char c : hiddenString.toCharArray()) {
			if(c == ' ') {
				display.append(' ');
			}
			else if(guessThinker.contains(c)) {
				display.append(c);
			}
			else {
				display.append("_");
			}
			display.append(" ");
		}
		System.out.println(display.toString().trim());

	}
	public static void displayHangman(int place) {
		String[] Hangman= {
				 """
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
		System.out.print(Hangman[place]);
	}

}
