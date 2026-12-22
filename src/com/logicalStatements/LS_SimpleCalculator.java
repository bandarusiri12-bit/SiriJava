package com.logicalStatements;

import java.util.Scanner;

public class LS_SimpleCalculator {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first number ");
		int num1 = sc.nextInt();

		System.out.println("Enter second number ");
		int num2 = sc.nextInt();
		
		System.out.println("Enter operator ");
		char operator = sc.next().charAt(0);
		
	
		if(operator==  '+') {
			System.out.println(num1+num2);

			
		}
		
		else if(operator == '-') {
			
			System.out.println(num1-num2 );

		}

		else if(operator == '*') {
			
			System.out.println( num1*num2);

		}
		
		else if(operator == '/') {
			System.out.println(num1/num2);

		}
		
		else {
			
			System.out.println(" Invalid ");

		}
	}

}
