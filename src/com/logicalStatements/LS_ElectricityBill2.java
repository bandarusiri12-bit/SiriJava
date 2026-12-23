package com.logicalStatements;

import java.util.Scanner;

public class LS_ElectricityBill2 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter units consumed");
		int units = sc.nextInt();
		
		
		if(units >=0 && units <=50) {
			System.out.println("total bill "+(units*0.50));
			
		}
		
		else if(units >=51 && units <=150) {
			
			System.out.println("total bill "+(units*0.75));

		}
		
		else if(units >=151 && units <=250) {
			
			System.out.println("total bill "+(units*1.20));

		}

		
		else {
			
			System.out.println("total bill "+(units*1.50));

		}
	}

}
