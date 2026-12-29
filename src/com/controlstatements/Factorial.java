package com.controlstatements;

import java.util.Scanner;

public class Factorial {
	int fact = 1;
	
	void factOfNumber(int n) {
		
		for (int i =5;i>=1 ; i--) {
			
			fact = fact*i;
			
		}
		
		System.out.println(fact);
	}
	

	 void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a n value");
		int n = sc.nextInt();
		factOfNumber(n);
		

	}

}
