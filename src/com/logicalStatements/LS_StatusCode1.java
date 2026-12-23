package com.logicalStatements;

import java.util.Scanner;

public class LS_StatusCode1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String yn ="";
		do {
			
			System.out.println("Enter a Status Code");
			int statusCode = sc.nextInt();
			
			
			switch(statusCode) {
			
			case 200 ->
				System.out.println("OK");
			
			
			case 201 -> System.out.println("created");
			case 202 -> System.out.println("Accepted");
			case 204 -> System.out.println("No content");
			
			case 400 -> System.out.println("Bad Request");
			case 401 -> System.out.println("Unauthorized");
			case 403 -> System.out.println("Forbidden");
			case 404 -> System.out.println("Not found");
			case 500 -> System.out.println("Internal Server Error");
			default -> System.out.println("Invalid");

			}
		
		
	
			System.out.println("Do you want to continue ..? Click Y for yes and N fo no");
			yn = sc.next();
			
	}while(yn.equalsIgnoreCase("y")); {
			System.out.println("Exit");
		
			sc.close();
		}

}
}