package com.controlstatements;

import java.util.Scanner;

public class SumOfNaturalNumbers {
	
	int  SumofNaturalNumbers(int n) {
		
		int sum =0;
		for(int i =1;i<=n;i++) {
			sum = sum+i;
			
			System.out.println(sum);
			
		}
		return sum;
		
		
	}
	

          void main(String[] args) {;
	
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a n number");
		int n = sc.nextInt();
	int sum =	SumofNaturalNumbers(n);

	}

}
