package app;
import java.util.*;
public class TicTacToe {
	public static void printBoard(char[][] board) {
		for(int i = 0; i < 3; i++) {
			for(int j = 0; j < 3; j++) {
				System.out.print("|"+board[i][j]);
			}
			System.out.println("|");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		char[][] ticTacToe = new char[3][3];
		for(int i = 0; i < 3; i++) {
			for(int j = 0; j < 3; j++) {
				ticTacToe[i][j]=' ';
			}
		}
		int moveCount = 0;
		while(true) {
			System.out.print("Player 1");
			int r1 = sc.nextInt();
			int c1 = sc.nextInt();
			if(ticTacToe[r1][c1] != ' ') {
				System.out.println("Cell already exists!");
				continue;
			}
			ticTacToe[r1][c1]='X';
			System.out.print("Player 2");
			int r2 = sc.nextInt();
			int c2 = sc.nextInt();
			if(ticTacToe[r2][c2] != ' ') {
				ticTacToe[r1][c1] = ' ';
				System.out.println("Cell already exists!");
				continue;
			}
			ticTacToe[r2][c2]='O';
			moveCount++;
			if(moveCount == 9) {
				System.out.print("Its draw");
				break;
			}
			printBoard(ticTacToe);
			if((ticTacToe[0][0] == 'X' && ticTacToe[0][1] == 'X' && ticTacToe[0][2] == 'X') ||
				(ticTacToe[0][0] == 'X' && ticTacToe[1][0] == 'X' && ticTacToe[2][0] == 'X') ||
				(ticTacToe[0][0] == 'X' && ticTacToe[1][1] == 'X' && ticTacToe[2][2] == 'X') ||
				(ticTacToe[0][1] == 'X' && ticTacToe[1][1] == 'X' && ticTacToe[2][1] == 'X') ||
				(ticTacToe[1][0] == 'X' && ticTacToe[1][1] == 'X' && ticTacToe[1][2] == 'X') ||
				(ticTacToe[0][2] == 'X' && ticTacToe[1][2] == 'X' && ticTacToe[2][2] == 'X') ||
				(ticTacToe[2][0] == 'X' && ticTacToe[2][1] == 'X' && ticTacToe[2][2] == 'X')) {
				System.out.println("Player 1 Wins!!");
				break;
			}
			else if((ticTacToe[0][0] == 'O' && ticTacToe[0][1] == 'O' && ticTacToe[0][2] == 'O') ||
					(ticTacToe[0][0] == 'O' && ticTacToe[1][0] == 'O' && ticTacToe[2][0] == 'O') ||
					(ticTacToe[0][0] == 'O' && ticTacToe[1][1] == 'O' && ticTacToe[2][2] == 'O') ||
					(ticTacToe[0][1] == 'O' && ticTacToe[1][1] == 'O' && ticTacToe[2][1] == 'O') ||
					(ticTacToe[1][0] == 'O' && ticTacToe[1][1] == 'O' && ticTacToe[1][2] == 'O') ||
					(ticTacToe[0][2] == 'O' && ticTacToe[1][2] == 'O' && ticTacToe[2][2] == 'O') ||
					(ticTacToe[2][0] == 'O' && ticTacToe[2][1] == 'O' && ticTacToe[2][2] == 'O')) {
					System.out.println("Player 2 Wins!!");
					break;
				}
			
			
		}
		sc.close();

	}

}
