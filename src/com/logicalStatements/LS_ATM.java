package com.logicalStatements;

import java.util.Scanner;

public class LS_ATM {

	public static void main(String[] args) {
		double balance =2000;
		Scanner sc = new Scanner(System.in);
		String ch = "";
		
		do {
		System.out.println(" 1 -> Check Balance");
		System.out.println(" 2 -> Deposit");
		System.out.println(" 3 -> withdraw");
		System.out.println(" Enter your transaction choice");
		int choice = sc.nextInt();
		
		switch(choice) {
		case 1 -> {
			
			System.out.println("Check balance:"+balance);


		}
		
		case 2 ->{
			
			
			System.out.println("Enter deposit amount");
			double amount = sc.nextDouble();
			if(amount>0) {


			balance = balance +amount;
			System.out.println("Deposit successful");

			System.out.println("Deposit:"+balance);
		}
		
			else {
				System.out.println("Deposit not successful");

			}}
			  
		case 3 ->{
			
			System.out.println("Enter withdraw amount");
			double wamount =sc.nextDouble();
			
			if(wamount <=balance) {
			balance = balance - wamount;
			System.out.println("Withdraw Successful");
			System.out.println("balance:"+balance);

		}
			
			else {
				System.out.println("Insufficient balance");

				
			}
		}
		default -> System.out.println("Invalid transaction");


		
		}
		System.out.println("Do you want to continue ..? click y for yes and n for NO");
		ch = sc.next();

		

		}while(ch.equalsIgnoreCase("y"));
		
		System.out.println("EXIT");
		sc.close();

	
	}
}
