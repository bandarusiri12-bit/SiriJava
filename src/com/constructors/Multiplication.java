package com.constructors;

import java.util.Scanner;

public class Multiplication {
	
	int mul =0;
	void mulOfNumber(int n) {
		for(int i=1; i<=10; i++) {
			
			mul =n*i;
			System.out.println(mul);

		}
		
	}


	 void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a n value");
		int n = sc.nextInt();
		mulOfNumber(n);

	}

}
