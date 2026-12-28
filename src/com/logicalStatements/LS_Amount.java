package com.logicalStatements;

import java.util.Scanner;

public class LS_Amount {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter a amount in INR");
		double amount = sc.nextDouble();
		
		System.out.println("Enter a target currency code");
		System.out.println(" 1 -> USD");
		System.out.println(" 2 -> EUR");
		System.out.println(" 3 -> GBP");
		System.out.println(" 4 -> JPY");
	
		int currency = sc.nextInt();

        switch(currency) {
        case 1 -> {
        	
        	double usd = amount*0.011;
    		System.out.println("USD :"+usd);

	
        }
		
        case 2 ->{
        	
        	double eur = amount*0.0095;
    		System.out.println("eur  :"+eur);

        }
		
        
        case 3 ->{
        	double gbp = amount*0.0082;
    		System.out.println("gbp  :"+gbp);

        	
        	
        }
        
        
        case 4 -> {
        	
        	double jpy = amount*1.70;
        	
        	System.out.println("jpy :"+jpy);
        }
        
        default -> System.out.println(" Invalid ");
		}
        sc.close();

	}

}
