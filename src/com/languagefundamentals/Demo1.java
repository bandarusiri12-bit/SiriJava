package com.languagefundamentals;
 import java.math.BigInteger;
 import java.math.BigDecimal;

public class Demo1 {
	
	

	public static void main(String[] args) {

		// wrapper objects
		
		
		Integer i1 =100;
		
		
		// wrapper objects can store in same memory it its range is -128 to 127 consider as wrapper cache 
		//if it is more than that it creates new memory address
		
		Integer i2 =200; // integer i2 and i3 can store in new memory address
		Integer i3 =300;
		
		Character c1='A';
		Boolean b1 =true;
		
		// Pre-defined normal objects
		
		String s ="java";
		System.out.println(s);
		
		// StringBuffer sb ="java"; // Type mismatch: cannot convert from String to StringBuffer
		// here we create a object
		
		StringBuffer sb = new StringBuffer("java hello"); 
		System.out.println(sb);

		// BigInteger cannot be resolved to a type
		// here BigInteger is not available in java.lang.package so we can import java.math.BigInteger
		// Type mismatch: cannot convert from int to BigInteger

			BigInteger bi = new BigInteger("10000000000000000000000000000000000");
			BigInteger bi2=new BigInteger("2333344566778899009876500000000");
			String s3 = new String();
			System.out.println(bi);
			System.out.println(bi2);
			System.out.println(s3);

			
			BigDecimal d1 =new BigDecimal("2345675678.345678");
			BigDecimal d2 =new BigDecimal("77777700000000000.345678");
			System.out.println(d1);
			System.out.println(d2);

	
		
		
	}

}
