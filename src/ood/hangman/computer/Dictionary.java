package ood.hangman.computer;

import java.util.random.RandomGenerator;

final public class Dictionary {
	
	private static final String[] dictionary = {"ECLECTIC", "TREAD", "SUNRISE", "WAVE", "SLANDER", "HOMOPHOBIC", "EUPHEMISM"};
	
	private static final int size = Dictionary.dictionary.length;
	
	Dictionary(){}
	
	public static String randomWord() {
		 RandomGenerator rng = RandomGenerator.getDefault();
		 int num = rng.nextInt(0, Dictionary.size);
		 return Dictionary.dictionary[num];
	}
}
