package com.logicalStatements;

import java.util.Scanner;

public class LS_SimpleCalculator1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int a = sc.nextInt();
		
		System.out.println("Enter another number");
		int b = sc.nextInt();
		System.out.println("Enter a operator");
		char operator = sc.next().charAt(0);
		
		switch(operator) {
		
		case '+' -> System.out.println(a + b);
		case '-' -> System.out.println(a-b);
		case '*' -> System.out.println(a*b);
		case '%' -> System.out.println(a % b);
		default -> System.out.println("Invalid operator");

		}

		sc.close();
		

	}

}
