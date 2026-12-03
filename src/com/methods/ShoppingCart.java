package com.methods;
import java.util.Scanner;
public class ShoppingCart {
	double Productprice;
	double Quantity;
	double total;
	double totaldiscount;
	double Final;

	 void main(String[] args) {

		System.out.println("main method started");
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your product price");
		double Productprice=sc.nextDouble();
		Product( Productprice);
		
		System.out.println("Enter your Quantity");
		double Quantity=sc.nextDouble();
		display( Quantity); 
		
		
		CalculateTotal();
		discount();
		displayFinal();
	}

		void Product(double price) {
			Productprice=price;
			System.out.println("The product price is "+price);
			
		}
	
		
		void display(double qprice) {
			Quantity=qprice;
			System.out.println("The quantity is "+qprice);
			
		}
	
	
	void CalculateTotal() {
		
		total=Productprice*Quantity;
		
		System.out.println("Total is  "+total);
	}

	void discount() {
	totaldiscount=total*30/100;
	System.out.println("Total discount is  "+totaldiscount);
	}
	
	void displayFinal() {
		
		Final=total-totaldiscount;
		System.out.println("Total Final amount is  "+Final);
	}

}
