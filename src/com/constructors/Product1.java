package com.constructors;

public class Product1 {
	
	String productName;
	double price;

	Product1(){
		
	}
		
	
	
	Product1(String productName,double price){
		this.productName=productName;
		this.price=price;
	}
	
	Product1(Product1 p1){
		this.productName=p1.productName;
		this.price=p1.price;
		
	}


	
	public static void main(String[] args) {
		System.out.println("main method started");
		Product1 p1 = new Product1("Laptop",998888);
		p1.display();
		Product1 p2 = new Product1(p1);
		p2.display();

	}
	
	void display() {
		System.out.println("product name is :"+productName);
		System.out.println("product price is :"+price);

		
	}

	
}
