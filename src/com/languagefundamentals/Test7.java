package com.languagefundamentals;

public class Test7 {
	
	public static void main(String[] args) {
		System.out.println("main method started");
		
		// Type mismatch: cannot convert from int to byte
		// so we can write byte as explicit
		// explicit type casting
		// byte b = 200;
		// byte range is -128 to 127;
		byte b1 = (byte)200; // byte  8 bits 2^8 =256 200-250 =-56 then it gives result -56
		System.out.println(b1);
		
		byte b2 =(byte)300; // 300-256 = 44
		System.out.println(b2);

		byte b3 =(byte)137; // 137-256 =-119
		System.out.println(b3); 

		// Type mismatch: cannot convert from int to short
		// short s = 34545;
		// short range is -32768 to 32768 
		// if the value within the types range -> same value
		// if the value is outside  of range the value wraps around based on the bit patterns
		
		short s =(short)34545; 
		
		System.out.println(s);

		short s1=(short)12345;
		System.out.println(s1);
		
		short s3=(short)456789;
		System.out.println(s3);
		
		int i =(int)5678900000000009L; // out of range so its wrap around based on bit patterns
		System.out.println(i);
		
		float f =99;  // this is widening conversion so there is no need of explict type
		System.out.println(f);                             
                                                                                                   
		double d =99;
		System.out.println(d); // widening


		double d1 =99.9;
		int i1 = (int)d1;  // narrowing double to 
		System.out.println(d1);
		System.out.println(i1);
		
		char c ='M';  // char-int-long-float-double
		int i2=c; // widening conversion
		System.out.println(i2);

		// Type mismatch: cannot convert from int to char
		int i3=89;
		char c3=(char)i3; // narrowing conversion
		System.out.println(c3);
		
		float f1 = 99; // int to float widening conversion
		System.out.println(f1);

		double d3=99.0; // 
		System.out.println(d3);
		
		long t1 = 98766; // int to long widening conversion
		System.out.println(t1);
		
		//Type mismatch: cannot convert from long to int
		
		// int t2 = 88888L;
		// System.out.println(t2);

		int t2 = (int)88888L;
		System.out.println(t2);
		 
		// char range from A to Z 65 -90 
		// a -z ->97 to 122
		char c4=90; 
		System.out.println(c4);

	}

}
