package com.logicalStatements;

import java.util.Scanner;

public class LS_Temperature {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the temperature");
		float temp = sc.nextFloat();
		
		
		if(temp<15 ) {
			
			System.out.println("cold");

		}
		
		else if(temp>=15 && temp<=24) {
			
			System.out.println("Normal");

		}

		
		else if (temp>=25 && temp<=35) {
			
			System.out.println("Warm");

		}
		
		
		else {
			System.out.println("Hot");

			
		}
	}

}
