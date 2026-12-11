package com.constructors;

public class Vehicle {
	
	String name;
	String brand;
	double price;
	
	
// Whenever we have parameterized constructor java compiler will not provide default constructor 
	
	Vehicle(String name,String brand,double price){
		
		this.name=name;
		this.brand=brand;
		this.price=price;
		
	}
	
	Vehicle(){
		System.out.println("no arg constructor called");
	}
	

	public static void main(String[] args) {
	

	}

}

class Scooty extends Vehicle {
	
	// Implicit super constructor Vehicle() is undefined. Must explicitly invoke another constructor
	
	// whenevere we dont have any constructor java compiler automatically calls default constructor and super(
	Scooty(){
		super("suziki","activa",99999);
	}


public static void main(String[] args) {
	System.out.println("main method started");
	
	Scooty s = new Scooty();
	s.display();
}

void display() {
	
	System.out.println("vehicle name is :"+name);
	System.out.println("vehicle brand is :"+brand);
	System.out.println("vehicle price is :"+price);


}
}

