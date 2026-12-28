package com.logicalStatements;

import java.util.Scanner;

public class LS_Vowels {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a character");
		char ch = sc.next().charAt(0);
		
		switch(ch) {
		
		case 'a','e' ,'i','o','u' ->{
			
			System.out.println("it is vowel");
			
		}
		
		default -> {
			
			if (Character.isLetter(ch)) {
				
				
				System.out.println(" consonant");
			}
			
			else {
				
				System.out.println(" invalid");

			}
		}
		
	

	}
		sc.close();

}
}