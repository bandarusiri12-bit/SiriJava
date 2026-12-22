package com.logicalStatements;

import java.util.Scanner;

public class LogicalStatementsLargestNum {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a integer value 1");
		int value1 = sc.nextInt();
		
		System.out.println("Enter a integer value 2");
		int value2 = sc.nextInt();

		System.out.println("Enter a integer value 3");
		int value3 = sc.nextInt();
	

	
	
	if(value1 >= value2 && value1>=value3) {
		
		System.out.println("value 1 largest Number");

		
	}
	
	else if(value2 >= value1 && value2>=value3) {
		
		System.out.println("value 2 largest Number");

	}
	
	else {
		
		System.out.println("value 3 largest Number");

	}
}
}