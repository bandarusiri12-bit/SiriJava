package com.controlstatements;

import java.util.Scanner;

public class SumOfOdd {
	
	int sum =0;
	void oddNumber(int n){
		

		for (int i=1 ; i<=n ; i++) {
			if(i % 2 ==1 && i != 0) {
				
			sum =sum + i;
				
				
			}
			
		}
		System.out.println(sum);

	}
	

	 void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a n value");
		int n = sc.nextInt();
		oddNumber( n);
		

	}

}
