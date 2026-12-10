package com.constructors;

public class Customer {

	String customerName;
	int customerId;
	long phoneNumber;
	

	
	public Customer(String customerName,int customerId,long phoneNumber) {
		this.customerName=customerName;
		this.customerId=customerId;
		this.phoneNumber=phoneNumber;
		System.out.println("three  arg constructor called");

		
	}
	

	
	public Customer(String customerName,int customerId) {
		this(customerName,customerId,999999999);
		System.out.println("two  arg constructor called");

	}
	
	
	
	public Customer(String customerName) {

	this(customerName,101);
	
		System.out.println("one arg constructor called");

		
	}
	
	 Customer() {
		this("siri");

		System.out.println("no  arg constructor called");

		
		
		
		
	}
	
	public static void main(String[] args) {
		System.out.println("main method started");
		
		Customer c=new Customer();
		c.display();
		
	
	}
	
	void display() {
		
		System.out.println("Customer name is :"+customerName);
		System.out.println("Customer id is :"+customerId);
		System.out.println("Phone number is :"+phoneNumber);


	}

}
