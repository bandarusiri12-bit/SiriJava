package com.operators;

public class Operators {

	public static void main(String[] args) {
		//Arithmetic operator
		
		int a = 10;
		int b =3;
		System.out.println(a+b*2); // 16
		
		//Relational 
		
		int c =20;
		int d = 15;
		System.out.println(c>d); // true
		System.out.println(c==d); // false
		
		//Logical
		
		int e = 10;
		int f = 20;
		
		System.out.println(e<f && f>15); // true
		System.out.println(e>f|| f>15); // true

		// Bitwise
		
		int g = 5;
		int h = 3;
		System.out.println(g & h); // 1
		System.out.println(g | h); // 7
		
		//Unary
		
		int i =10;
		System.out.println(++i); // 11
		System.out.println(i++); // 11
		System.out.println(i); // 12
		
		//Ternary
		
		int j = 25;
		int k = 20;
		int result =(j>k )?j:k;
		System.out.println(result); // 25
		
		//Shift
		
		int m = 8;
		System.out.println(m << 1); // 16 // left shift
		System.out.println(m >> 1); // 4 // right shift
		
		int n =10;
		int p = 5;
		int result1 = ++n + p-- * 2;
		System.out.println(result1); // 21    










	}

}
