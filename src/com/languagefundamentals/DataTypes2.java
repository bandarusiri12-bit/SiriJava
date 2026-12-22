package com.languagefundamentals;
import java.math.BigInteger;
import java.math.BigDecimal;
import java.math.RoundingMode;
public class DataTypes2 {

	public static void main(String[] args) {
		BigInteger b1 = new BigInteger("23335677888");
		BigInteger b2 = new BigInteger("888889997888");

		BigDecimal b3 =new BigDecimal("77778888.99999");
		BigDecimal b4= new BigDecimal("22222222.22222");
		
		System.out.println(b1.add(b2));
		System.out.println(b1.subtract(b2));
		System.out.println(b1.multiply(b2));
		System.out.println(b1.divide(b2));
		System.out.println();

		System.out.println(b3.add(b4));
		System.out.println(b3.subtract(b4));
		System.out.println(b3.multiply(b4));
		System.out.println(b3.divide(b4,5,RoundingMode.HALF_UP));




	

	}

}
