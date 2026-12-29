package com.controlstatements;

import java.util.Scanner;

public class DigitSum {
	
	static int sum =0;
	static void digit(int n){
		
		for(;n>0;) {
			sum = sum+(n%10);
			n = n / 10;
			
			
		}
		
		System.out.println(sum);
		
	}
	
	

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a digits");
		int n = sc.nextInt();
		
		digit(n);

	}

}
