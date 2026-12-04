package com.methods;

public class GST {

	
	 void main(String[] args) {
		System.out.println("main method started");
		
		int mobileprice=15000;
		long bankbalance=50000000000L;
		float GST=18.5F;
		double discount=12.5;
		
		double GSTamount =(mobileprice*GST/100); 
		System.out.println("GST amount is:"+GSTamount);
		
		double discountamount=(mobileprice*discount/100);
		System.out.println("discount amount is:"+discountamount);

		double finalprice=(mobileprice+GST -discountamount);
		
		System.out.println("final price is:"+finalprice);
		
		double bankbalanceamount=(bankbalance-finalprice);
		System.out.println("bank balance amount is:"+bankbalanceamount);


	}

}
