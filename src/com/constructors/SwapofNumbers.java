package com.constructors;
import java.util.Scanner;

public class SwapofNumbers {
	
	public static void main (String[] args) {
	
	Scanner sc = new Scanner(System.in);
	System.out.println("enter the a value");
	int a = sc.nextInt();
	
	System.out.println("enter the b value");
	int b = sc.nextInt();

	System.out.println("before swap a values is :"+a);
	System.out.println("before swap b values is :"+b);
       // int c = a;
		// a = b;
	//	b = c;
		
		
		a = a+b ;// 30 - 10 = 20 is b value
		b = a -b;
		a = a - b;
		;// 30  -10 = 20 is a 
		System.out.println("after swap a values is :"+a);
		System.out.println("after swap b values is :"+b);


		
	}
	


}
