package com.operators;

import java.util.Scanner;

public class BitwiseEvenorOdd {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println(" enter the a value");
		int a =sc.nextInt();

		System.out.println(" enter the b value");
		int b =sc.nextInt();
		
		if ((a & 1)==0) {
			System.out.println(" even number "+a);
		}
			else {
				System.out.println(" odd number: "+a);

			}

			
		if ((b & 1)==0) {
			System.out.println(" even number "+b);
		}
			else {
				System.out.println(" odd number: "+b);

			}


	}

}
