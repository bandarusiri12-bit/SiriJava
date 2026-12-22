package com.logicalStatements;

import java.util.Scanner;

public class LS_ElectricityBill {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter units");
		int units=sc.nextInt();
		
		if(units<=100) {
			
			System.out.println("Low usage");

		}
		
		else if(units>=101 && units<=200) {
			
			System.out.println("Medium usage");

			
		}
		
		else if(units>=201 && units<=300) {
			
			System.out.println("High usage");

		}

		else {
			
			System.out.println("Very high usage");

		}
	}

}
