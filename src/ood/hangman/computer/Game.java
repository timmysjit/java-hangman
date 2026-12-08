package ood.hangman.computer;

import java.util.Scanner;

public class Game {
	private int attempts;
	private final String word;
	private int[] letters;
	private Scanner sc = new Scanner(System.in);
	
	public Game(int attempts){
		this.attempts = attempts;
		this.word = Dictionary.randomWord();	
		this.letters = new int[26];
	}
	
	public int takeInput() {
		System.out.println("Your guess: ");
		String s = this.sc.nextLine();
		
		if (s.length() != 1) {
			System.out.println("You can only enter one character at a time!");
			return 1;
		}
		
		s = s.toUpperCase();
		if (!(s.charAt(0) <= 'Z' && s.charAt(0) >= 'A')) {
			System.out.println("You can only enter alphabet letters!");
			return 1;
		}
		
		if (this.letters[s.charAt(0) - 'A'] == 1) {
			System.out.println("You have already made this guess");
			return 1;
		}
		
		this.letters[s.charAt(0) -'A'] = 1;
		
		boolean flag = false;
		for (int i = 0; i < this.word.length(); i++) {
			if (this.word.charAt(i) == s.charAt(0))
				flag = true;
		}
		if (!flag) {
			this.attempts--;
			System.out.println("There are no " + s + "'s in the word.");
		} else {
			System.out.println("That guess is correct");
		}
		
		return 0;
				
	}
	
	public void printCurrent() {
		String s = "";
		for (int i = 0; i < this.word.length(); i++) {
			if (this.letters[this.word.charAt(i) - 'A'] == 0)
				s += '_';
			else
				s += this.word.charAt(i);
		}
		System.out.println("The word now looks like this: " + s);
	}
	
	public int checkForWin() {
		if (this.attempts == 0)
			return 0;
		for (int i = 0; i < this.word.length(); i++) {
			if (this.letters[this.word.charAt(i) - 'A'] == 0)
				return 1;
		}
		return 2;
	}
	
	public String getWord() {
		return this.word;
	}
	
	public int getAttempts() {
		return this.attempts;
	}
}
