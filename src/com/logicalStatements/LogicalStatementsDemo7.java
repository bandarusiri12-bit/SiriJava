package com.logicalStatements;

import java.util.Scanner;

public class LogicalStatementsDemo7 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a integer value");
		int value = sc.nextInt();
		
		if(value>0) {
			
			System.out.println("Positive");
		}

		else if (value<0) {
			
			System.out.println("Negative");

		}
		
		
		else {
			System.out.println("Zero");

			
		}
	}

}
