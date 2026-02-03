package charPractice;

import java.util.Scanner;

public class Practice04 {

	
	public static void main(String[] args) {
		
		char[] word = {'h', 'e', 'l', 'l', 'o'}; 
		char[] display = new char[word.length] ;
		
		
		Scanner sc = new Scanner(System.in); 
				
				while(true) { 
		for (char c: display) { 
			System.out.print ((c == '\u0000' ? '_' : c) + " ");
		}
					
		System.out.println();

		System.out.println("Guess a letter: ");

		char guess = sc.next().charAt(0); 
		
		boolean found = false; 
		for(int i= 0 ; i< word.length; i++) { 
			if (word[i] == guess) { 
				display [i] = guess; 
				found = true; 
			}
		}
		
		if (!found) System.out.println("Not found!");
		
	}
}

}