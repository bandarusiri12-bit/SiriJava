package com.logicalStatements;

import java.util.Scanner;

public class LS_FoodMenu {

	public static void main(String[] args) {
		
		int total =0;
		Scanner sc = new Scanner(System.in);
	String ch = "";
		


do {
	System.out.println("FOOD MENU*************");
	System.out.println("10 -> Biryani");
	System.out.println("9 -> Pizza");
	System.out.println("8 -> Burger");

		
		System.out.println("Enter your choice");
		int choice = sc.nextInt();
		
		switch(choice) {
		case 10 -> {
			System.out.println("You selected Biryani");
			System.out.println("Amount :200");
			System.out.println("Bill:"+(total =total+200 ) );


		}
		case 9 ->{
			System.out.println("You selected Pizza");
			System.out.println("Amount :150");
			System.out.println("Bill:"+(total =total+150  ));

			
		}
		case 8 -> {
			System.out.println("You selected Burger");
			System.out.println("Amount :100");
			System.out.println("Bill:"+(total =total+100  ));

			
		
		}
		
		default -> System.out.println("Invalid choice");
		}
		
		System.out.println("Do you  want to continue ..? click yes for y and No for n");
		ch =sc.next();
		}
		
		while(ch.equalsIgnoreCase("y"));
System.out.println("totalbill:"+total);


System.out.println("Exit");

			


	
		
		sc.close();

	}
	
}


