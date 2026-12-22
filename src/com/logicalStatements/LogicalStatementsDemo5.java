package com.logicalStatements;
import java.util.Scanner;
public class LogicalStatementsDemo5 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age");
		int age = sc.nextInt();
		
		if (age>=18 ) {
			
			System.out.println("your are eligibile to vote");
		
		
		if(age>=60) {
			System.out.println("your are eligibile for senior citizen");

			
		}
		
		else {
			System.out.println("your are not eligible for senior citizen");

		}
		}
	
		else {
			System.out.println("your are not eligible for vote");

		}
 
	}

}
