package com.methods;

public class MethodsTest {
// NO RETURN TYPE+PARAMETERS
	public static void main(String[] args) {
		System.out.println("main method started");
		addition(10,10,10);
		multiplication(5.5F,3.0F); 
		hello(); // no parameters

	}

	static void addition(int a,int b,int c) {
		System.out.println("addition method called");
		System.out.println("addition:"+(a+b+c));
	}
	
	static void multiplication(float f1,float f2 ) {
		System.out.println("multiplication method called");
		
		// whenever the method is parameters ,the method must called by arguments
		
		System.out.println("multiply:"+f1*f2);
		System.out.println("");



	}
	
	// NO RETURN TYPE NO PARAMETERS
	
	static void hello() {
		
		System.out.println("hello method is called");
	}
}
