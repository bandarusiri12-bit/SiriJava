package com.controlstatements;

import java.util.Scanner;

public class CountofDigits {

	int count =0;
	void count(int n ) {
		
		for(; n>0 ; ) {
			count++;

			n =n/10;
		
	
			
		}
		System.out.println("count :"+count);
		
	}
	
	
	 void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a digits");
		int n = sc.nextInt();
		count(n);

	}

}
