package com.logicalStatements;

import java.util.Scanner;

public class LS_WeekDays1 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		String yn = "";
		
		do {
			
			System.out.println("Enter a day");
			int day = sc.nextInt();
		
		
		switch(day) {
		
		case 1 -> System.out.println("Monday");
		case 2 -> System.out.println("Tuesday");
		case 3 -> System.out.println("Wednesday");
		case 4 -> System.out.println("Thursday");
		case 5 -> System.out.println("Friday");
		case 6 -> System.out.println("Saturday");
		case 7 -> System.out.println("Sunday");
		default -> System.out.println("Invalid");


		}
		
		System.out.println("Do you want to continue ..? click y for yes and n for No");
	 yn =sc.next();

	}while(yn.equalsIgnoreCase("y"));
		System.out.println("EXIT");
	
		
sc.close();
}
}