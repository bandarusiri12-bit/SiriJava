package com.methods;
import java.util.Scanner;

public class Product {

	double price;
	//double discount=30.0;
	double discountamount;
	Scanner sc=new Scanner(System.in);

	 void main(String[] args) {
		 System.out.println("main method started");

		
		System.out.println("enter your price amount");

		double price=sc.nextDouble();
		
		
		System.out.println("enter your discount amount");

		double discount=sc.nextDouble();
		

		Discount( discount,price);
		 finalPrice(price);
		
	}
	void Discount(double discount, double price) {
	discountamount=(price*discount/100);
	System.out.println("discount amount is:"+discountamount);
	
	


	}
	
	void finalPrice(double price) {
		price=price-discountamount;
		System.out.println("final price is:"+price);

	}

}
