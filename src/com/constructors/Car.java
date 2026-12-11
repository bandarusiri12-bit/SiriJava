package com.constructors;

public class Car {
	String brand;
	String model;
	int year;

	
	
	Car (String brand, String model,int year){
		
		this.brand=brand;
		this.model=model;
		this.year=year;
	}
	
	
	Car(String brand, String model){
		
		this(brand,model,2003);
		

	}
	
	
	Car(String brand){
		
		this(brand,"honda");
		
	}
	
	
	Car(){
		this("activa");
		System.out.println("no arg constructor called");
	
	}
	
	public static void main(String[] args) {
		System.out.println("main method started");
		Car c1 = new Car();
		c1.carInfo();
		

	}
	
	void carInfo() {
		
		System.out.println("brand of the car is :"+brand);
		System.out.println("model of the car is :"+model);
		System.out.println("year of the car is :"+year);


	}

	
}
