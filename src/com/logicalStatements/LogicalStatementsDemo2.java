package com.logicalStatements;
import java.util.Scanner;

public class LogicalStatementsDemo2 {

	public static void main(String[] args) {
		
		String password  = "Java123";
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your value");
		String input = sc.nextLine();
		 // we cannot check string using equal operator so we can use .equals
		if(password.equals(input)) {
			
			
			System.out.println("Acces Granted");
		}
		
		else {
			
			System.out.println("Acces Denied");

		}

	}

}
