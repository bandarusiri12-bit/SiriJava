package com.logicalStatements;

import java.util.Scanner;

public class LS_CharacterCheck {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Character input");
		String input =sc.next();
		

		char ch = input.charAt(0);

		if( ch >='A' && ch <='Z') {
			System.out.println("Upper case");

			
		}
		
		else if(ch >='a' && ch <='z') {
			System.out.println("Lower case");

			
		}
		
		else if(ch >='0' && ch<='9') {
			
			System.out.println("digit");

		}
		
		else {
			System.out.println("Special Character");

			
		}
	}

}
