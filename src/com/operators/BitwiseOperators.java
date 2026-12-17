package com.operators;

public class BitwiseOperators {

	public static void main(String[] args) {
		System.out.println(true & true);// true
		System.out.println(true & false);// false
		System.out.println(false & true);// false
		System.out.println(false & false);// false

		System.out.println(85 & 15);// 5
		System.out.println(123 & 31);// 27
		System.out.println(79 & 53);// 5
		System.out.println(45 & 18);// 0

		System.out.println("**************************");

		System.out.println(true | true);// true
		System.out.println(true | false);// true
		System.out.println(false | true);// true
		System.out.println(false | false);// false

		System.out.println(85 | 15); //95   
		System.out.println(123 | 31); //127
		 System.out.println(79 | 53); //127
		System.out.println(45 | 18); //63

		System.out.println("**************************");

		System.out.println(true ^ true);// false
		System.out.println(true ^ false);// true
		System.out.println(false ^ true);// true
		System.out.println(false ^ false);// false

	System.out.println(85 ^ 15); // 90
		System.out.println(123 ^ 31); //100
	System.out.println(79 ^ 53); // 122
		System.out.println(45 ^ 18); // 63

		System.out.println("**************************");
		System.out.println(~10);// -(n+1)


	}

}
