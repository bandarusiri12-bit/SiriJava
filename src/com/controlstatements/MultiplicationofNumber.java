package com.controlstatements;

import java.util.Scanner;

public class MultiplicationofNumber {
	
	int  Multiply( int n) {
		int mul=0;

		for(int i=1; i<=10;i ++) {
	
            mul =n*i;
            System.out.println(mul);
				
				
			}
			return mul;
		}
		
	

	 void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println(" Enter a n value");
		int n = sc.nextInt();
		
		int mul=Multiply(n);

	}

}
