package com.operators;
import java.util.Scanner;

public class Bitwiseop {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(" enter the a value");
		int a =sc.nextInt();

		System.out.println(" enter the b value");
		int b =sc.nextInt();
		
		a = a ^b;
		b =a^b;
		a=a^b;
		System.out.println(" a value is: "+a);
		System.out.println(" b value is: "+b);



	}

}
