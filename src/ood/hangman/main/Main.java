package ood.hangman.main;

import ood.hangman.computer.Game;

public class Main {
	
	public static void main(String[] args) {
		System.out.println("Initializing Hangman game");
		System.out.println("Welcome to Hangman!");
		Game game = new Game(8);
		System.out.println("Computer has chosen its word");
		
		int status = game.checkForWin();
		while (status ==1) {
			game.printCurrent();
			System.out.println("You have " + game.getAttempts() + " guesses left.");
			while (game.takeInput() == 1);
			status = game.checkForWin();
		}
		if (status == 0) {
			System.out.println("You're completely hung.");
			System.out.println("The word was: " + game.getWord());
			System.out.println("You lose.");
		} else {
			System.out.println("You got the word.");
			System.out.println("You guessed the word: " + game.getWord());
			System.out.println("You win.");
		}
		
	}
}
