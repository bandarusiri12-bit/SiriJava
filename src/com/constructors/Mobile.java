package com.constructors;

public class Mobile {
	
	String brand;
	String model;
	double price;
	int storage;
	
	// no arg Constructor
	
	Mobile(){
		
		System.out.println("no arg constructor called");
	}
	
	
	// parameterized constructor with two parameters
	
	Mobile(String brand,String model){
		this.brand=brand;
		this.model=model;
		
	}
	
	//parameterized constructor with three parameters
	
	Mobile(String brand,String model,double price){
		this.brand=brand;
		this.model=model;
		this.price=price;
	}
	
	//parameterized constructor with four parameters
	
	Mobile(String brand,String model,double price,int storage){
		this.brand=brand;
		this.model=model;
		this.price=price;
		this.storage=storage;
		
	}

	 void main(String[] args) {
		System.out.println("main method started");
		
		Mobile m1=new Mobile();
		m1.brand="vivo";
		m1.model="samsung galaxy";
		m1.price=987;
		m1.storage=88;
		m1.display();
		
		Mobile m2=new Mobile("nokia","samsung galaxyb56");
		m2.display();
		
		Mobile m3=new Mobile("lenovo","iphone15",9000);
		m3.display();
		
		Mobile m4=new Mobile("poco","iphone 16",8000,200);
		m4.display();

	}
	 
	 void display() {
			System.out.println("brand is:"+brand);
			System.out.println("model is:"+model);
			System.out.println("price is:"+price);
			System.out.println("storage is:"+storage);
			System.out.println("******************");



 
	 }

}
