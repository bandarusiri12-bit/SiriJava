package com.logicalStatements;

import java.util.Scanner;

public class LS_CricketTeam {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a jersey Number");
		int jersyNumber = sc.nextInt();
		
		switch(jersyNumber) {
		case 3:
			System.out.println("Rohit Sharma ");
			System.out.println("Wonder Kid ");
			break;

		
		case 4:
			
			System.out.println("Sachin ");
			
			System.out.println("Hitman ");
			
			break;

		case 9:
			
			System.out.println("Virat ");
			System.out.println("bap ");
			break;

	
		}
		
sc.close();
	}

}
