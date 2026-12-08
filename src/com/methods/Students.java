package com.methods;

public class Students {

	int result;
	
	 void main(String[] args) {

		System.out.println("main method started");
		add(10,20);
		sub(result,20);
		mul(result,5);
		div(result,10);
	}
	
	void add(int a ,int b) {
	result=a+b;
	System.out.println("addition:"+result);
	}

	void sub(int a,int c) {
		int result=a-c;
		
		
		System.out.println("subtraction:"+result);

	}
	
	void mul(int a , int d) {
		
		int result=a*d;
		
		System.out.println("multiplication:"+result);

	}
	
	void div(int a, int e) {
		
		int result=a%e;
		System.out.println("division:"+result);

	}
}
