package com.controlstatements;

import java.util.Scanner;

public class SumOfEven {
	int sum =0;
	void evenNumber(int n) {
		for(int i =2 ; i<=n ; i+=2) {
			
			sum = sum+i;
		
			
		}
		System.out.println(sum);

		
		
	}
	

	 void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a n value");
		int n =sc.nextInt();
		evenNumber(n);
		
	}

}
