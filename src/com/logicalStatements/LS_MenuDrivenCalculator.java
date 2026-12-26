package com.logicalStatements;

import java.util.Scanner;

public class LS_MenuDrivenCalculator {

	public static void main(String[] args) {
	

		Scanner sc =new Scanner(System.in);
		System.out.println("Menu Driven Calculator");
		String ch = "";
		
		do {

		

			System.out.println("1 -> +");
			System.out.println("2 -> -");

			System.out.println("3 -> *");
			
			
			System.out.println("Enter your Choice");
			int choice = sc.nextInt();
			


			System.out.println("Enter a number");
			int number1 = sc.nextInt();

			System.out.println("Enter another number");
			int number2 = sc.nextInt();
			
			
		

			switch(choice) {
			
			
			case 1 ->{
				
	
				
			
				System.out.println("Addition:"+ (number1+number2));

			}
			
			case 2 ->{
			
			
			
				System.out.println("Subtraction:"+(number1 -number2));
				
			}
			
			
			case 3 ->{
				
			
				System.out.println("Multiplication:"+number1*number2);
			}
				default -> System.out.println("Invalid");
				
			}
			
			System.out.println("Do you want to continue click y for yes and n for no");
			ch = sc.next();
			
			
			}while(ch.equalsIgnoreCase("y"));
			
			System.out.println("Exit");
			sc.close();

	
		}
			
		
	}


