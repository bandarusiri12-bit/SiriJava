package com.constructors;

public class Product {

	String name;
	String model;
	double price;
	

 Product (String name,String model,double price){
	 this.name=name;
	 this.model=model;
	 this.price=price;
	 
		System.out.println("product constructor called");

	 
 }
 
 
 Product(){
	 
	 System.out.println("no arg constructor called");
 }
	
public static void main(String[] args) {
	
	System.out.println("main method started");
	
	
}
}


class Laptop extends Product {
	
	Laptop(){
	
	super("msi","vivobook",100000);
	System.out.println("laptop constructor called");
}


public static void main(String[] args) {
	
	Laptop p =new Laptop();
	p.display();
	
	
}

void display() {
	
	System.out.println("product name:"+name);
	System.out.println("product model:"+model);
	System.out.println("product price:"+price);



}
}

